package com.example.hospitalcrud.dao.repositories.dao;

import com.example.hospitalcrud.config.Constants;
import com.example.hospitalcrud.dao.model.Patient;
import com.example.hospitalcrud.dao.repositories.PatientDao;
import com.google.gson.Gson;
import com.mongodb.client.*;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

@Repository
public class PatientRepository implements PatientDao {
    private final Gson gson;

    public PatientRepository(Gson gson) {
        this.gson = gson;
    }

    public List<Patient> getAll(){
        List<Patient> patients = new ArrayList<>();

        try (MongoClient mongo = MongoClients.create(Constants.DDB_URL)) {
            MongoDatabase db = mongo.getDatabase("Hospital");
            MongoCollection<Document> collection = db.getCollection("patients");

            Bson projectionFields = Projections.fields(
                    Projections.include("_id", "name", "birthDate", "phone")
            );

            FindIterable<Document> docs = collection.find()
                    .projection(projectionFields);

            for (Document document: docs) {
                Patient pat = gson.fromJson(document.toJson(), Patient.class);
                patients.add(pat);
            }
        }

        return patients;
    }

    public ObjectId save(Patient patient){ //Add.
        try (MongoClient mongo = MongoClients.create(Constants.DDB_URL)) {
            MongoDatabase db = mongo.getDatabase("Hospital");
            MongoCollection<Document> collection = db.getCollection("patients");

            Document doc = Document.parse(gson.toJson(patient));
            collection.insertOne(doc);

            return doc.getObjectId("_id");
        }
    }

    public void update(Patient patient){
        try (MongoClient mongo = MongoClients.create(Constants.DDB_URL)) {
            MongoDatabase db = mongo.getDatabase("Hospital");
            MongoCollection<Document> collection = db.getCollection("patients");

            Bson filter = eq("_id", patient.getId());

            Bson updates = Updates.combine(
                    Updates.set("name", patient.getName()),
                    Updates.set("birthDate", patient.getBirthDate().toString()),
                    Updates.set("phone", patient.getPhone())
            );

            collection.updateOne(filter, updates);
        }
    }

    @Override
    public boolean delete(ObjectId id, boolean confirmation) {
        try (MongoClient mongo = MongoClients.create("mongodb://root:root@192.168.1.131:27017/?authSource=admin")) {
            MongoDatabase db = mongo.getDatabase("Hospital");
            MongoCollection<Document> collection = db.getCollection("patients");

            return collection.deleteOne(eq("_id", id)).getDeletedCount() > 0;
        }
    }
}
