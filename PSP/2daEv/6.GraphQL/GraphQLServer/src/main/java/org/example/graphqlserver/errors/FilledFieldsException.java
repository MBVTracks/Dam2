package org.example.graphqlserver.errors;

public class FilledFieldsException extends RuntimeException {
    public FilledFieldsException(String message) {
        super(message);
    }
}
