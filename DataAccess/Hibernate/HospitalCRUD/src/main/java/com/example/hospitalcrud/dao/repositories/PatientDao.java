package com.example.hospitalcrud.dao.repositories;

import com.example.hospitalcrud.dao.model.Patient;

import java.util.List;

public interface PatientDao {
    Patient getPatient(String username);
    List<Patient> getAllPatients();
    int save(Patient patient);
    void update(Patient patient);
}
