package com.example.javaspringfx.domain.model;

import lombok.Data;

@Data
public class User {
    private int id;
    private String name;
    private String password;
    private boolean isAdmin;

    public User(String name, String password) {
        this.name = name;
        this.password = password;
    }
}
