package org.example.graphqlserver.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="TRACKS")
public class Track {
    @Id
    @Column(name="track_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String title;
    private int duration;
    @Column(name="is_single")
    private boolean isSingle;
    @ManyToOne
    @JsonIgnore
    @JoinColumn(name="album_id")
    private Album album;
}
