package org.example.graphqlserver.errors;

public class ApiError {
    private final String message;

    public ApiError(String message) {
        this.message = message;
    }
}
