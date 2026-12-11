package com.example.hospitalcrud.dao.repositories.jpa;

import com.example.hospitalcrud.config.ConfigJPA;
import com.example.hospitalcrud.dao.model.Patient;
import com.example.hospitalcrud.dao.repositories.PatientDao;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PatientRepository implements PatientDao {
    private final ConfigJPA configJPA;

    public PatientRepository(ConfigJPA configJPA) {
        this.configJPA = configJPA;
    }

    @Override
    public Patient getPatient(String username) {
        Patient patient = null;

        try (EntityManager em = configJPA.getEntityManager()){
            patient = em.createQuery("FROM Patient p WHERE p.credential.username = :username", Patient.class)
                    .setParameter("username", username)
                    .getSingleResult();
        }
        catch (PersistenceException e) {
            e.printStackTrace();
        }

        return patient;
    }

    @Override
    public List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<Patient>();

        try (EntityManager em = configJPA.getEntityManager()) {
            patients = em.createQuery("FROM Patient", Patient.class).getResultList();
        }
        catch (PersistenceException e) {
            e.printStackTrace();
        }

        return patients;
    }

    @Override
    public int save(Patient patient){ //Add.
        EntityTransaction tx = null;

        try (EntityManager em = configJPA.getEntityManager()){
            tx = em.getTransaction();
            tx.begin();
            em.persist(patient);
            tx.commit();
        }
        catch (PersistenceException e) {
            if (tx != null && tx.isActive()) tx.rollback();
            e.printStackTrace();
        }

        return patient.getId();
    }

    @Override
    public void update(Patient patient) {

        EntityTransaction tx = null;

        try (EntityManager em = configJPA.getEntityManager()) {
            tx = em.getTransaction();
            tx.begin();

            Patient p = em.find(Patient.class, patient.getId());

            p.setName(patient.getName());
            p.setBirthDate(patient.getBirthDate());
            p.setPhone(patient.getPhone());

            tx.commit();
        }
        catch (PersistenceException e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        }
    }
}

