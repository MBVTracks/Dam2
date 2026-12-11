package com.example.hospitalcrud.dao.repositories.dao;

import com.example.hospitalcrud.config.Constants;
import com.example.hospitalcrud.dao.model.Credential;
import com.example.hospitalcrud.dao.repositories.CredentialDao;
import com.google.gson.Gson;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import lombok.extern.log4j.Log4j2;
import org.bson.Document;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Repository;
import org.yaml.snakeyaml.scanner.Constant;

import static com.mongodb.client.model.Filters.eq;

@Log4j2
@Repository
public class CredentialRepository implements CredentialDao {
    private final Gson gson;

    public CredentialRepository(Gson gson) {
        this.gson = gson;
    }

    @Override
    public ObjectId save(Credential credential) {
        try (MongoClient mongo = MongoClients.create(Constants.DDB_URL)) {
            MongoDatabase db = mongo.getDatabase("Hospital");
            MongoCollection<Document> collection = db.getCollection("credential");

            Document document = collection.find(
                    Filters.eq("username", credential.getUsername())
            ).first();

            if (document != null)
                throw new RuntimeException("User already exist!");

            Document doc = Document.parse(gson.toJson(credential));
            collection.insertOne(doc);

            return doc.getObjectId("_id");
        }
    }

    @Override
    public boolean delete(ObjectId id) {
        try (MongoClient mongo = MongoClients.create(Constants.DDB_URL)) {
            MongoDatabase db = mongo.getDatabase("Hospital");
            MongoCollection<Document> collection = db.getCollection("credential");

            return collection.deleteOne(eq("_id",id)).getDeletedCount() > 0;
        }
    }

    @Override
    public Credential getUser(Credential credential) {
        try (MongoClient mongo = MongoClients.create(Constants.DDB_URL)) {
            MongoDatabase db = mongo.getDatabase("Hospital");
            MongoCollection<Document> collection = db.getCollection("credential");
            Document document = collection.find(
                    Filters.and(
                            Filters.eq("username", credential.getUsername()),
                            Filters.eq("password", credential.getPassword())
                    )
            ).first();

            if (document == null)
                throw new RuntimeException("Error to find user.");

            return gson.fromJson(document.toJson(), Credential.class);
        }
    }
}
