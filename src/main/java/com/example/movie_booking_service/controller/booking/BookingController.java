package com.example.movie_booking_service.controller.booking;

import com.example.movie_booking_service.dto.BookingRequest;
import com.example.movie_booking_service.dto.BookingResponse;
import com.example.movie_booking_service.service.booking.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bookings")
public class BookingController {
    private final BookingService bookingService;


    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(@Valid @RequestBody BookingRequest request){
        BookingResponse bookingResponse = bookingService.createBooking(request);
        return new ResponseEntity<>(bookingResponse, HttpStatus.CREATED);
    }



}
