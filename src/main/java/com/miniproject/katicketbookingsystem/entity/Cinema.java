package com.miniproject.katicketbookingsystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.miniproject.katicketbookingsystem.enums.CinemaStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(name = "cinemas")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Cinema {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cinema_id")
    Long id;

    String name;
    String address;
    String city;

    @Enumerated(EnumType.STRING)
    CinemaStatus status = CinemaStatus.OPEN;

    @OneToMany(mappedBy = "cinema", cascade = CascadeType.ALL)
    @JsonIgnore
    List<Room> rooms;
}
