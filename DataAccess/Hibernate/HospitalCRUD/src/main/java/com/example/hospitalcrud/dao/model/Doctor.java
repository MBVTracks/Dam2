package com.example.hospitalcrud.dao.model;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "DOCTOR")
public class Doctor implements Serializable {
    @Id
    @Column(name = "doctor_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column
    private String name;
    @Column
    private String specialization;
    @OneToOne(mappedBy = "doctor")
    private Credential credential;
}
