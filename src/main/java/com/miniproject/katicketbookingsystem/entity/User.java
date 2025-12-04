package com.miniproject.katicketbookingsystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.miniproject.katicketbookingsystem.enums.UserRole;
import com.miniproject.katicketbookingsystem.enums.UserStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(name = "users")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    @Column(name = "user_id")
    Long id;

    @Column(name = "full_name", nullable = false)
    String fullName;

    @Column(nullable = false, unique = true)
    String email;

    @Enumerated(EnumType.STRING)
    UserRole role = UserRole.CUSTOMER;

    @Enumerated(EnumType.STRING)
    UserStatus status = UserStatus.UNVERIFIED;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    List<Booking> bookings;
}
