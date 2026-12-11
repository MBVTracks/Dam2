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
@Table(name = "PATIENT")
public class Patient implements Serializable {
    @Id
    @Column(name = "patient_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column
    private String name;
    @Column(name = "date_of_birth")
    private LocalDate birthDate;
    @Column
    private String phone;
    @OneToOne(mappedBy = "patient")
    private Credential credential;
}
