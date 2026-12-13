package com.example.javaspringfx.domain.model;

import lombok.Data;
import lombok.Getter;

import java.util.List;

@Data
@Getter
public class Group {
    private int id;
    private String name;
    private String password;
    private User admin;
    private List<User> users;
    private boolean isPublic;
    public Group(String name, String password, User admin, List<User> users, boolean isPublic) {
        this.name = name;
        this.password = password;
        this.admin = admin;
        this.users = users;
        this.isPublic = isPublic;
    }
}
