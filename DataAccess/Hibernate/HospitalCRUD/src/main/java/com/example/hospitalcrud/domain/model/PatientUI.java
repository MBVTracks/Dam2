package com.example.hospitalcrud.domain.model;

import com.example.hospitalcrud.dao.model.Credential;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class PatientUI {
    private int id;
    private String name;
    private LocalDate birthDate;
    private String phone;
    private double paid;
    private Credential credential;
}

