package com.example.movie_booking_service.entity;

import com.example.movie_booking_service.domain.common.BookingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "bookings")
@Getter
@Setter
public class Booking {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Show show;

    private String userId;

    private BigDecimal amount;

    private BigDecimal tax;

    private BigDecimal totalAmount;

    @ManyToMany
    @JoinTable(
            name = "booking_seats",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "seat_id")
    )
    private List<Seat> seats;

    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus;

    private Instant createdAt;

    private Instant updatedAt;

    public void markConfirmed() {
        this.bookingStatus = BookingStatus.CONFIRMED;
        this.updatedAt = Instant.now();
    }

    public void markFailed(String reason) {
        this.bookingStatus = BookingStatus.FAILED;

        this.updatedAt = Instant.now();
    }


}
