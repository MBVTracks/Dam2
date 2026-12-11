package com.example.hospitalcrud.dao.repositories;

import com.example.hospitalcrud.dao.model.MedRecord;

import java.util.List;

public interface MedRecordDao {
    List<MedRecord> getAll(int id);
    int save(MedRecord medRecord); //Add.
    void update(MedRecord medRecord);
    int delete(int id);

}
