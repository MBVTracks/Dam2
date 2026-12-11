package com.example.hospitalcrud.dao.model;

import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
public class MedRecord {
    @XmlElement
    private int id;
    @XmlElement
    private int idPatient;
    @XmlElement(name = "doctor")
    private int idDoctor;
    @XmlElement
    private String diagnosis;
    @XmlElement(name = "date")
//    @XmlJavaTypeAdapter(value = LocalDateAdapter.class)
    private LocalDate date;
    @XmlElementWrapper(name = "medications")
    @XmlElement(name = "medication")
    private List<Medication> medications;
}
