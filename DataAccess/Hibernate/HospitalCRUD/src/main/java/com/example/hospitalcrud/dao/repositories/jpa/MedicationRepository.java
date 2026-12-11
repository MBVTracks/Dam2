package com.example.hospitalcrud.dao.repositories.jpa;

import com.example.hospitalcrud.common.Constants;
import com.example.hospitalcrud.config.ConfigJPA;
import com.example.hospitalcrud.dao.model.Medication;
import com.example.hospitalcrud.dao.repositories.MedicationDao;
import jakarta.persistence.EntityManager;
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
public class MedicationRepository implements MedicationDao {

    private final ConfigJPA configJPA;
    private final Logger logger = Logger.getLogger(Constants.LOGGER);

    public MedicationRepository(ConfigJPA configJPA) {
        this.configJPA = configJPA;
    }

    @Override
    public List<Medication> getMedicationByRecord(int id) {
        List<Medication> medications = new ArrayList<>();

        try(EntityManager em = configJPA.getEntityManager()) {
            medications = em.createQuery("FROM Medication m WHERE m.medRecord.id = :id", Medication.class)
                    .setParameter("id", id)
                    .getResultList();
        } catch (PersistenceException e){
            logger.log(Level.SEVERE, e.getMessage(), e);
        }

        return medications;
    }
}
