package com.example.hospitalcrud.dao.repositories.jpa;

import com.example.hospitalcrud.common.Constants;
import com.example.hospitalcrud.config.ConfigJPA;
import com.example.hospitalcrud.dao.model.Credential;
import com.example.hospitalcrud.dao.repositories.CredentialDao;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.logging.Level;
import java.util.logging.Logger;

@Log4j2
@Repository
@Profile("jdbc")
public class CredentialRepository implements CredentialDao {
    private final ConfigJPA configJPA;
    private final Logger logger = Logger.getLogger(Constants.LOGGER);

    public CredentialRepository(ConfigJPA configJPA) {
        this.configJPA = configJPA;
    }

    @Override
    public void save(Credential credential) { //Add.
        EntityTransaction tx = null;

        try (EntityManager em = configJPA.getEntityManager()) {
            tx = em.getTransaction();
            tx.begin();
            em.persist(credential);
            tx.commit();
        }
        catch (PersistenceException e) {
            if (tx != null && tx.isActive()) tx.rollback();
            logger.log(Level.SEVERE, e.getMessage(), e);
        }
    }

    @Override
    public boolean delete(int id) {
        EntityTransaction tx = null;

        try (EntityManager em = configJPA.getEntityManager()){
            tx = em.getTransaction();
            tx.begin();

            Credential credential = em.find(Credential.class, id);
            if (credential != null)
                em.remove(credential);
            tx.commit();
        }
        catch(PersistenceException e) {
            if (tx != null && tx.isActive()) tx.rollback();
            logger.log(Level.SEVERE, e.getMessage(), e);
        }

        return false;
    }

    @Override
    public Credential getUserByName(String username) {
        Credential credential = null;

        try (EntityManager em = configJPA.getEntityManager()) {
            credential = em.createQuery("FROM Credential c WHERE c.username = :username", Credential.class)
                    .setParameter("username", username)
                    .getSingleResult();
        } catch (PersistenceException e){
            logger.log(Level.SEVERE, e.getMessage(), e);
        }

        return credential;
    }
}
