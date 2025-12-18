package com.example.movie_booking_service.service.booking;

import java.util.List;

public interface SeatInventoryService {
    void lockSeats(Long bookingId, Long showId, List<Long> seatIds);
    void confirmSeats(Long showId, List<Long> seatIds);
    void releaseSeats(Long showId, List<Long> seatIds);
}
