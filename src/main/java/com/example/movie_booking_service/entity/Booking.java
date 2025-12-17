package com.example.movie_booking_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="bookings")
@Getter
@Setter
public class Booking {
    private Long id;

    @ManyToOne
    private Show show;

    private String userId;

    private double amount;

    private double tax;

    private double totalAmount;
}
