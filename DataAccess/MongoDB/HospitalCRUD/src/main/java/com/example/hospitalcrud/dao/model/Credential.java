package com.example.hospitalcrud.dao.model;

import com.google.gson.annotations.SerializedName;
import lombok.*;
import org.bson.types.ObjectId;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Credential {
    @SerializedName("_id")
    private ObjectId id;
    private String username;
    private String password;
    @SerializedName("patient_id")
    private ObjectId patientId;
    @SerializedName("doctor_id")
    private ObjectId doctorId;
    private String role;
    private Patient patient;

    public Credential(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
}
