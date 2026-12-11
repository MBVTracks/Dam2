package com.example.hospitalcrud.dao.model;

import com.google.gson.annotations.SerializedName;
import lombok.Builder;
import lombok.Data;
import org.bson.types.ObjectId;
import java.time.LocalDate;

@Data
@Builder
public class Patient {
    @SerializedName("_id")
    private ObjectId id;
    private String name;
    private LocalDate birthDate;
    private String phone;
    private double paid;

    public Patient(ObjectId id, String name, LocalDate birthDate, String phone, double paid) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.phone = phone;
        this.paid = paid;
    }
}
