package com.example.hospitalcrud.dao.repositories.jpa;

import com.example.hospitalcrud.common.Constants;
import com.example.hospitalcrud.config.ConfigJPA;
import com.example.hospitalcrud.dao.model.MedRecord;
import com.example.hospitalcrud.dao.repositories.MedRecordDao;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Log4j2
@Repository
@Profile("jdbc")
public class MedRecordRepository implements MedRecordDao {
    private final ConfigJPA configJPA;

    private final Logger logger = Logger.getLogger(Constants.LOGGER);

    public MedRecordRepository(ConfigJPA configJPA) {
        this.configJPA = configJPA;
    }

    private EntityManager getEntityManager(){
        return configJPA.getEntityManager();
    }

    private EntityTransaction getEntityTransaction(){
        return configJPA.getEntityManager().getTransaction();
    }

    @Override
    public MedRecord getMedRecord(int id) {
        MedRecord medRecord = null;

        try (EntityManager em = configJPA.getEntityManager()) {
            medRecord = em.createQuery("FROM MedRecord md WHERE md.id = :id", MedRecord.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
        catch (PersistenceException exception){
           exception.printStackTrace();
        }

        return medRecord;
    }

    @Override
    public List<MedRecord> getAll(int id) {
        List<MedRecord> medRecordList = new ArrayList<>();

        try (EntityManager em = getEntityManager()) {
            medRecordList = em.createQuery("FROM MedRecord m WHERE m.patient.id = :id", MedRecord.class)
                    .setParameter("id", id)
                    .getResultList();
        } catch (PersistenceException ex) {
            logger.log(Level.SEVERE, ex.getMessage(), ex);
        }

        return medRecordList;
    }

    @Override
    public int save(MedRecord medRecord) {//Add.
        EntityTransaction tx = getEntityTransaction();

        try (EntityManager em = getEntityManager()){
            tx = em.getTransaction();
            tx.begin();
            em.persist(medRecord);
            tx.commit();
        } catch (PersistenceException e){
            if (tx != null && tx.isActive()) tx.rollback();
            logger.log(Level.SEVERE, e.getMessage(), e);
        }

        return medRecord.getId();
    }

    @Override
    public void update(MedRecord medRecord) {
        EntityTransaction tx = getEntityTransaction();

        try (EntityManager em = getEntityManager()) {
            tx = em.getTransaction();
            tx.begin();
            em.merge(medRecord);
            tx.commit();
        }
        catch(PersistenceException exception){
            if (tx != null && tx.isActive()) tx.rollback();
            logger.log(Level.SEVERE, exception.getMessage(), exception);
        }
    }

    @Override
    public int delete(int id) {
        EntityTransaction tx = getEntityTransaction();

        try (EntityManager em = getEntityManager()) {
            tx = em.getTransaction();
            tx.begin();

            MedRecord medRecord = em.find(MedRecord.class, id);
            if (medRecord != null)
                em.remove(medRecord);

            tx.commit();
        }
        catch (PersistenceException ex) {
            logger.log(Level.SEVERE, ex.getMessage(), ex);
            if (tx != null && tx.isActive()) tx.rollback();
        }

        return id;
    }
}
