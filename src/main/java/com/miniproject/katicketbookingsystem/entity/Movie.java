package com.miniproject.katicketbookingsystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.miniproject.katicketbookingsystem.enums.MovieStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Data
@Entity
@Table(name = "movies")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movie_id")
    Long id;

    String title;

    @Column(columnDefinition = "TEXT")
    String description;

    Integer duration; // Phút

    @Column(name = "release_date")
    LocalDate releaseDate;

    String genre;
    String posterUrl;
    String trailerUrl;

    @Enumerated(EnumType.STRING)
    MovieStatus status = MovieStatus.COMING_SOON;

    @OneToMany(mappedBy = "movie")
    @JsonIgnore
    List<Showtime> showtimes;
}
