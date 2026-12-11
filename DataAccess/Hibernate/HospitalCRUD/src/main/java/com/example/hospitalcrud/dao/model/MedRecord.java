package com.example.hospitalcrud.dao.model;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "MED_RECORD")
@XmlAccessorType(XmlAccessType.FIELD)
public class MedRecord implements Serializable {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "doctor_id")
    private int idDoctor;
    @Column(name = "diagnosis")
    private String diagnosis;
    @Column
    private LocalDate date;
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;
    @OneToMany(mappedBy = "medRecord", cascade = CascadeType.ALL)
    private List<Medication> medications;
}
