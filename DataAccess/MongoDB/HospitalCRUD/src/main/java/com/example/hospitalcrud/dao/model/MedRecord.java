package com.example.hospitalcrud.dao.model;

import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.bson.types.ObjectId;
import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
public class MedRecord {
    @SerializedName("_id")
    private ObjectId id;
    @SerializedName("patient_id")
    private ObjectId patientId;
    @SerializedName("doctor_id")
    private ObjectId doctorId;
    private String diagnosis;
    private LocalDate date;
    private List<Medication> medications;

    public MedRecord(){
    }
}
