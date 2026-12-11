package com.example.hospitalcrud.dao.repositories.dao;

import com.example.hospitalcrud.config.Constants;
import com.example.hospitalcrud.dao.model.Payment;
import com.example.hospitalcrud.dao.repositories.PaymentDao;
import com.google.gson.Gson;
import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Projections;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PaymentRepository implements PaymentDao {

    private final Gson gson;

    public PaymentRepository(Gson gson) {
        this.gson = gson;
    }

    @Override
    public List<Payment> getPaymentsByPatient(ObjectId patientId) {
        List<Payment> paymentList = new ArrayList<>();

        try (MongoClient mongo = MongoClients.create(Constants.DDB_URL)) {
            MongoDatabase db = mongo.getDatabase("Hospital");
            MongoCollection<Document> collection = db.getCollection("payments");

            Bson filter = Filters.eq("patient_id", patientId);

            Bson projectionFields = Projections.fields(
                    Projections.include(
                            "patient_id",
                            "payment_date",
                            "amount"
                    )
            );

            FindIterable<Document> docs = collection.find(filter)
                    .projection(projectionFields);

            for(Document document : docs) {
                Payment payment = gson.fromJson(document.toJson(), Payment.class);
                paymentList.add(payment);
            }
        }

        return paymentList;
    }
}
