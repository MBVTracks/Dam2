package com.example.hospitalcrud.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class MedicationUI {
    private int id;
    private String medicationName;
    private int medRecordId;
    private String dosage;
}
