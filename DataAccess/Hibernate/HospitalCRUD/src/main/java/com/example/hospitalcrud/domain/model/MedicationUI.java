package com.example.hospitalcrud.domain.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MedicationUI {
    private int id;
    private String medicationName;
    private String dosage;
}
