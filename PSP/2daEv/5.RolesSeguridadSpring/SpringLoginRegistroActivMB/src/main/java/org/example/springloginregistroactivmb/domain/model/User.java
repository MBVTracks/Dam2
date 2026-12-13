package org.example.springloginregistroactivmb.domain.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@Entity
@NoArgsConstructor
@Table(name = "USERS")
public class User implements Serializable {
    @Id
    @Column(name = "user_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "user_name")
    private String username;
    @Column(name = "user_password")
    private String password;
    @Column(name = "user_mail")
    private String mail;
    @Column(name = "user_activate")
    private boolean activated;
    @Column(name = "user_code")
    private String code;

    @ManyToMany
    @JoinTable(
            name = "USERS_ROLES",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private List<Role> roles;

    @OneToMany(mappedBy = "user")
    private List<Album> albums;

    public User(String username, String password, String mail, boolean activated, String code) {
        this.username = username;
        this.password = password;
        this.mail = mail;
        this.activated = activated;
        this.code = code;
    }
}
