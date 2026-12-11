package com.example.hospitalcrud.dao.model;

import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.bson.types.ObjectId;

@Data
@Builder
@AllArgsConstructor
public class Doctor {
    @SerializedName("_id")
    private ObjectId id;
    private String name;
    private String specialization;

    public String toStringFile() {
        return id + ";" + name;
    }
}
