package com.example.movie_booking_service.service.booking;

import com.example.movie_booking_service.dto.BookingRequest;
import com.example.movie_booking_service.entity.Booking;

public interface BookingMapper {
    public Booking initateBooking(BookingRequest request);
}
