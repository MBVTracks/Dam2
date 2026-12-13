package org.example.springloginregistroactivmb.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private static int autonumerico = 0;
    private int id;
    private String username;
    private String password;
    private String mail;
    private boolean activated;
    private String code;

    public User(String username, String password, String mail, boolean activated) {
        autonumerico++;
        this.id = autonumerico;
        this.username = username;
        this.password = password;
        this.mail = mail;
        this.activated = activated;
    }
}
