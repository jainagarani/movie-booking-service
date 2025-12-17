package com.example.movie_booking_service.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="seats")
@Getter
@Setter
public class Seat {
    @Id
    @GeneratedValue
    private Long id;
    private String rowNumber;
    private int seatNumber;

    @ManyToOne
    private SeatType seatType;

    @ManyToOne
    private Screen screen;
}
