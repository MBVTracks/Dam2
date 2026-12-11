package com.example.hospitalcrud.dao.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "CREDENTIAL")
public class Credential implements Serializable {
    @Id
    @Column
    private String username;
    @Column
    private String password;
    @OneToOne
    @JsonIgnore
    @JoinColumn(name = "patient_id")
    private Patient patient;
    @OneToOne
    @JsonIgnore
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;
    @Column
    @Enumerated(EnumType.STRING)
    private Role role;
}