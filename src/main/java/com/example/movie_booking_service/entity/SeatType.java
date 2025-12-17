package com.example.movie_booking_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="seattypes")
@Getter
@Setter
public class SeatType {
    @Id
    @GeneratedValue
    private Long id;
    private String type;
    private double basePrice;
}
