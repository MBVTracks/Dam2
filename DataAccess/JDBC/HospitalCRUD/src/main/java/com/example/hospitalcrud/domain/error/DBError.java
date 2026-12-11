package com.example.hospitalcrud.domain.error;

public class DBError extends RuntimeException {
    public DBError(String message) {
        super(message);
    }
}
