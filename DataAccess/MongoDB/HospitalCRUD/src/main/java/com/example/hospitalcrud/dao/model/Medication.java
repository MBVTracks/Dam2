package com.example.hospitalcrud.dao.model;

import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class Medication {
    @SerializedName("medication_name")
    private String medicationName;
    private String dosage;
}
