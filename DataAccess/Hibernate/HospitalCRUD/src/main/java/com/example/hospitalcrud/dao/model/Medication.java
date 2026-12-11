package com.example.hospitalcrud.dao.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "MEDICATION")
public class Medication implements Serializable {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "medication_name")
    private String medicationName;
    @Column(name = "dosage")
    private String dosage;
    @ManyToOne
    @JoinColumn(name = "med_record_id")
    private MedRecord medRecord;

    public Medication(String medicationName, String dosage) {
        this.medicationName = medicationName;
        this.dosage = dosage;
    }
}
