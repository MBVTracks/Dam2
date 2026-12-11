package com.example.hospitalcrud.dao.repositories.dao;

import com.example.hospitalcrud.config.Constants;
import com.example.hospitalcrud.dao.model.Doctor;
import com.example.hospitalcrud.dao.repositories.DoctorDao;
import com.google.gson.Gson;
import com.mongodb.client.*;
import com.mongodb.client.model.Projections;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DoctorRepository implements DoctorDao {
    private final Gson gson;

    public DoctorRepository(Gson gson) {
        this.gson = gson;
    }

    @Override
    public List<Doctor> getAll() {
        List<Doctor> doctorList = new ArrayList<>();

        try (MongoClient mongo = MongoClients.create(Constants.DDB_URL)) {
            MongoDatabase db = mongo.getDatabase("Hospital");
            MongoCollection<Document> collection = db.getCollection("doctors");

            Bson projectionFields = Projections.fields(
                    Projections.include("name", "specialization"));

            FindIterable<Document> docs = collection.find()
                    .projection(projectionFields);

            for (Document document : docs) {
                Doctor doctor = gson.fromJson(document.toJson(), Doctor.class);
                doctorList.add(doctor);
            }
        }

        return doctorList;
    }
}
