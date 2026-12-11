package com.example.hospitalcrud.dao.repositories.dao;

import com.example.hospitalcrud.config.Constants;
import com.example.hospitalcrud.dao.model.MedRecord;
import com.example.hospitalcrud.dao.repositories.MedRecordDao;
import com.google.gson.Gson;
import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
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
public class MedRecordRepository implements MedRecordDao {

    private final Gson gson;

    public MedRecordRepository(Gson gson) {
        this.gson = gson;
    }

    @Override
    public List<MedRecord> getAll(ObjectId patientId) {
        List<MedRecord> medRecords = new ArrayList<>();

        try (MongoClient mongo = MongoClients.create(Constants.DDB_URL)) {
            MongoDatabase db = mongo.getDatabase("Hospital");
            MongoCollection<Document> collection = db.getCollection("medRecord");

            Bson filter = Filters.eq("patient_id", patientId);

            Bson projectionFields = Projections.fields(
                    Projections.include(
                            "doctor_id",
                            "patient_id",
                            "diagnosis",
                            "date",
                            "medications"
                    )
            );

            FindIterable<Document> docs = collection.find(filter)
                    .projection(projectionFields);

            for (Document document: docs) {
                MedRecord medRecord = gson.fromJson(document.toJson(), MedRecord.class);
                medRecords.add(medRecord);
            }
        }

        return medRecords;
    }

    @Override
    public ObjectId save(MedRecord medRecord) { //Add.
        try (MongoClient mongo = MongoClients.create(Constants.DDB_URL)) {
            MongoDatabase db = mongo.getDatabase("Hospital");
            MongoCollection<Document> collection = db.getCollection("medRecord");

            Document doc = Document.parse(gson.toJson(medRecord));
            collection.insertOne(doc);

            return doc.getObjectId("_id");
        }
    }

    @Override
    public void update(MedRecord medRecord) {
        try (MongoClient mongo = MongoClients.create(Constants.DDB_URL)) {
            MongoDatabase db = mongo.getDatabase("Hospital");
            MongoCollection<Document> collection = db.getCollection("medRecord");

            Bson filter = eq("_id", medRecord.getId());

            List<Document> medications = medRecord.getMedications()
                    .stream()
                    .map(medication ->
                            Document.parse(gson.toJson(medication)))
                    .toList();

            Bson updates = Updates.combine(
                    Updates.set("diagnosis", medRecord.getDiagnosis()),
                    Updates.set("date", medRecord.getDate().toString()),
                    Updates.set("medications", medications)
            );

            collection.updateOne(filter, updates);
        }
    }

    @Override
    public void delete(ObjectId id) {
        try (MongoClient mongo = MongoClients.create("mongodb://root:root@192.168.1.131:27017/?authSource=admin")) {
            MongoDatabase db = mongo.getDatabase("Hospital");
            MongoCollection<Document> collection = db.getCollection("medRecord");

            collection.deleteOne(eq("_id", id)).getDeletedCount();
        }
    }
}
