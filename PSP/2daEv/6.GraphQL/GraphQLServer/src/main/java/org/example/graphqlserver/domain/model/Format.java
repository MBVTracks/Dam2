package org.example.graphqlserver.domain.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name="FORMATS")
public class Format {
    @Id
    @Column(name="format_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String type;
    private String edition;
    @Column(name="release_date")
    private LocalDate releaseDate;
    private boolean available;
}
