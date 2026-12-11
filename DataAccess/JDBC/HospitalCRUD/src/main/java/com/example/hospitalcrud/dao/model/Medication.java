package com.example.hospitalcrud.dao.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class Medication {
    private int id;
    private String medicationName;
    private int medRecordId;
    private String dosage;

    public Medication(String medicationName, int medRecordId, String dosage) {
        this.medicationName = medicationName;
        this.medRecordId = medRecordId;
        this.dosage = dosage;
    }
}
