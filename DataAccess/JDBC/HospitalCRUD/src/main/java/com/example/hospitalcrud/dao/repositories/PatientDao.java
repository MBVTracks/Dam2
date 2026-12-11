package com.example.hospitalcrud.dao.repositories;

import com.example.hospitalcrud.dao.model.Patient;

import java.util.List;

public interface PatientDao {
    List<Patient> getAll();
    int save(Patient patient);
    void update(Patient patient);
    int delete(int id, boolean confirm);
}
