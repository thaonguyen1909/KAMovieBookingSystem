package com.miniproject.katicketbookingsystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.miniproject.katicketbookingsystem.enums.CinemaStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Entity
@Table(name = "rooms")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String name;

    @Enumerated(EnumType.STRING)
    CinemaStatus status = CinemaStatus.OPEN;

    @ManyToOne
    @JoinColumn(name = "cinema_id", nullable = false)
    Cinema cinema;

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL)
    @JsonIgnore
    List<Seat> seats;
}
