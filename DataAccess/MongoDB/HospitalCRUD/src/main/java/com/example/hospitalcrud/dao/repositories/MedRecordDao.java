package com.example.hospitalcrud.dao.repositories;

import com.example.hospitalcrud.dao.model.MedRecord;
import org.bson.types.ObjectId;
import java.util.List;

public interface MedRecordDao {
    List<MedRecord> getAll(ObjectId patientId);
    ObjectId save(MedRecord medRecord); //Add.
    void update(MedRecord medRecord);
    void delete(ObjectId id);
}
