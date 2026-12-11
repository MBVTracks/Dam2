package com.example.hospitalcrud.dao.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class Credential {
    private String username;
    private String password;
    private int patientId;
    private int doctorId;
}
