package com.example.hospitalcrud.dao.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "PAYMENT")
public class Payment implements Serializable {
    @Column(name = "patient_id")
    private int idPatient;
    @Column
    private double amount;
    @Column(name = "payment_date")
    private LocalDate paymentDate;
    @Id
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    public Payment(double amount, int idPatient) {
        this.amount = amount;
        this.idPatient = idPatient;
    }
}
