package org.example.springloginregistroactivmb.domain.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Album {
    private static int autonumerico;
    private int id;
    private String name;
    private String gender;
    private double price;

    public Album(String name, String gender, double price) {
        autonumerico ++;
        this.id = autonumerico;
        this.name = name;
        this.gender = gender;
        this.price = price;
    }
}
