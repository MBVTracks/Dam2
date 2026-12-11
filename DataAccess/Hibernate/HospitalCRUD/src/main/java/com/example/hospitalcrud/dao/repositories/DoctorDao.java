package com.example.hospitalcrud.dao.repositories;

import com.example.hospitalcrud.dao.model.Doctor;
import com.example.hospitalcrud.dao.model.Patient;

import java.util.List;

public interface DoctorDao {
    List<Doctor> getDoctors();
}
