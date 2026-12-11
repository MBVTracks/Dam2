package com.example.hospitalcrud.dao.repositories;

import com.example.hospitalcrud.dao.model.Payment;
import org.bson.types.ObjectId;

import java.util.List;

public interface PaymentDao {
    List<Payment> getPaymentsByPatient(ObjectId patientId);
}
