package com.example.movie_booking_service.entity;

import com.example.movie_booking_service.domain.common.SeatStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="showseats")
@Getter
@Setter
public class ShowSeat {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Show show;

    @ManyToOne
    private Seat seat;

    @Enumerated(EnumType.STRING)
    private SeatStatus seatStatus;


}
