package com.miniproject.katicketbookingsystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.miniproject.katicketbookingsystem.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "bookings")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    Long id;

    @Column(name = "booking_time")
    LocalDateTime bookingTime = LocalDateTime.now();

    @Column(name = "total_price")
    Double totalPrice;

    @Enumerated(EnumType.STRING)
    BookingStatus bookingStatus = BookingStatus.PENDING;

    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;

    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL)
    @JsonIgnore
    List<Ticket> ticket;



}
