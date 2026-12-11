package com.example.hospitalcrud.domain.error;

public class DUPLICATED_USERNAME extends RuntimeException {
    public DUPLICATED_USERNAME(String message) {
        super(message);
    }
}
