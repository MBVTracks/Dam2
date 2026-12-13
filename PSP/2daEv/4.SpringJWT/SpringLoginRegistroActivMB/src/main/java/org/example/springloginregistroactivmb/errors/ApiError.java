package org.example.springloginregistroactivmb.errors;

import lombok.Getter;

@Getter
public class ApiError {
    private String mensaje;

    public ApiError(String mensaje) {
        this.mensaje = mensaje;
    }
}
