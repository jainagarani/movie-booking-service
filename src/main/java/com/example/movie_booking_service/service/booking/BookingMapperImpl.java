package com.example.movie_booking_service.service.booking;

import com.example.movie_booking_service.domain.common.BookingStatus;
import com.example.movie_booking_service.dto.BookingRequest;
import com.example.movie_booking_service.dto.ShowResponse;
import com.example.movie_booking_service.entity.Booking;
import com.example.movie_booking_service.entity.Seat;
import com.example.movie_booking_service.entity.Show;
import com.example.movie_booking_service.repository.SeatRepository;
import com.example.movie_booking_service.repository.ShowRepository;
import com.example.movie_booking_service.repository.ShowSeatRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Component
public class BookingMapperImpl implements   BookingMapper{
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;

    public BookingMapperImpl(ShowRepository showRepository, SeatRepository seatRepository) {
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
    }

    @Override
    public Booking initateBooking(BookingRequest request) {
        Show show = showRepository.findById(request.getShowId())
                .orElseThrow(()-> new EntityNotFoundException("Show not found"));
        List<Seat> seats = seatRepository.findAllById(request.getSeatIds());

        Booking booking = new Booking();
        booking.setUserId(request.getUserId()+""); // lightweight reference
        booking.setShow(show);
        booking.setSeats(seats);
        booking.setTotalAmount(BigDecimal.valueOf(100.00));
        booking.setBookingStatus(BookingStatus.INITIATED);
        booking.setCreatedAt(Instant.now());

        return booking;

    }
}
