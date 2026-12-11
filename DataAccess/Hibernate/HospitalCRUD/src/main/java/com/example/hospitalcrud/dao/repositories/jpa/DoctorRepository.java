package com.example.hospitalcrud.dao.repositories.jpa;

import com.example.hospitalcrud.config.ConfigJPA;
import com.example.hospitalcrud.dao.model.Doctor;
import com.example.hospitalcrud.dao.model.Patient;
import com.example.hospitalcrud.dao.repositories.DoctorDao;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DoctorRepository implements DoctorDao {
    private final ConfigJPA configJPA;

    public DoctorRepository(ConfigJPA configJPA) {
        this.configJPA = configJPA;
    }

    @Override
    public List<Doctor> getDoctors() {
        List<Doctor> doctorList = new ArrayList<>();

        try (EntityManager em = configJPA.getEntityManager()) {
            doctorList = em.createQuery("FROM Doctor", Doctor.class).getResultList();
        } catch (PersistenceException e) {
            e.printStackTrace();
        }

        return doctorList;
    }
}
