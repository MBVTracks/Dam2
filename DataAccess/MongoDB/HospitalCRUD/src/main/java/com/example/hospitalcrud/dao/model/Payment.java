package com.example.hospitalcrud.dao.model;

import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.bson.types.ObjectId;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
public class Payment {
    @SerializedName("_id")
    private ObjectId id;
    @SerializedName("patient_id")
    private ObjectId idPatient;
    private double amount;
    @SerializedName("payment_date")
    private LocalDate paymentDate;
}
