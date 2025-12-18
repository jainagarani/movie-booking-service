package com.example.movie_booking_service.dto;

import com.example.movie_booking_service.domain.common.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingResponse {
    private Long bookingId;
    private BookingStatus bookingStatus;
    private String message;
}
