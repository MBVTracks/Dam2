package org.example.springloginregistroactivmb.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@Entity
@NoArgsConstructor
@Table(name = "ALBUMS")
public class Album implements Serializable {
    @Id
    @Column(name = "album_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "album_name")
    private String name;
    @Column(name = "album_genre")
    private String genre;
    @Column(name = "album_price")
    private double price;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "user_id")
    private User user;

    public Album(String name, String genre, double price, User user) {
        this.name = name;
        this.genre = genre;
        this.price = price;
        this.user = user;
    }
}
