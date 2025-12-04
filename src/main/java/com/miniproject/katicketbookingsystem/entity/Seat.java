package com.miniproject.katicketbookingsystem.entity;

import com.miniproject.katicketbookingsystem.enums.SeatStatus;
import com.miniproject.katicketbookingsystem.enums.SeatType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Entity
@Data
@Table(name = "seats")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "row_name")
    String rowName;

    @Column(name = "seat_number")
    Integer seatNumber;

    @Enumerated(EnumType.STRING)
    SeatType type;

    @Enumerated(EnumType.STRING)
    SeatStatus status = SeatStatus.AVAILABLE;

    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    Room room;

}
