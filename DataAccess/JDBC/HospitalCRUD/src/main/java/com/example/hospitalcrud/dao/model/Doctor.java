package com.example.hospitalcrud.dao.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class Doctor {
    private int id;
    private String name;
    private String specialization;
    private String phone;
}
