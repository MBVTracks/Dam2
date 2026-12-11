package com.example.hospitalcrud.dao.repositories;

import com.example.hospitalcrud.dao.model.Patient;
import org.bson.types.ObjectId;

import java.util.List;

public interface PatientDao {
    List<Patient> getAll();
    ObjectId save(Patient patient);
    void update(Patient patient);
    boolean delete (ObjectId id, boolean confirmation);
}
