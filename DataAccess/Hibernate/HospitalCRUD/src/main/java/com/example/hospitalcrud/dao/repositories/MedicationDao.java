package com.example.hospitalcrud.dao.repositories;

import com.example.hospitalcrud.dao.model.Medication;
import java.util.List;

public interface MedicationDao {
    List<Medication> getMedicationByRecord(int id);
}
