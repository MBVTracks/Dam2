package com.example.hospitalcrud.dao.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Payment {
    private int id;
    private int idPatient;
    private double amount;
    private LocalDate paymentDate;
}
