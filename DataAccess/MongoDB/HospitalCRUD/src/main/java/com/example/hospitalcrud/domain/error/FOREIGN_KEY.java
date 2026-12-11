package com.example.hospitalcrud.domain.error;

public class FOREIGN_KEY extends RuntimeException {
    public FOREIGN_KEY(String message) {
        super(message);
    }
}
