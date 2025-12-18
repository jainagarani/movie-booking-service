package com.example.movie_booking_service.service.booking;

import com.example.movie_booking_service.domain.common.PaymentResult;
import com.example.movie_booking_service.dto.BookingRequest;
import com.example.movie_booking_service.dto.BookingResponse;
import com.example.movie_booking_service.entity.Booking;
import com.example.movie_booking_service.entity.Seat;
import com.example.movie_booking_service.repository.BookingRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class BookingService {

    private final PaymentService paymentService;
    private final SeatInventoryService seatInventoryService;
    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;


    public BookingService(PaymentService paymentService, SeatInventoryService seatInventoryService, BookingRepository bookingRepository, BookingMapper bookingMapper) {
        this.paymentService = paymentService;
        this.seatInventoryService = seatInventoryService;
        this.bookingRepository = bookingRepository;
        this.bookingMapper = bookingMapper;
    }

    @Transactional
    public BookingResponse createBooking(BookingRequest request){
        Booking booking = bookingRepository.save(bookingMapper.initateBooking(request));

        //lock seats

        seatInventoryService.lockSeats(booking.getId(), request.getShowId(), request.getSeatIds());

        //payment
        PaymentResult result = paymentService.processPayment(booking.getId(), booking.getTotalAmount(), "paymentmethod");


        //handle payment
        if(result.equals(PaymentResult.SUCCESS)){
            confirmBooking(booking);
        }else{
            seatInventoryService.releaseSeats(request.getShowId(), request.getSeatIds());
            booking.markFailed("Payment Failure");
            bookingRepository.save(booking);
        }

        BookingResponse response = new BookingResponse();
        response.setBookingId(booking.getId());
        response.setBookingStatus(booking.getBookingStatus());
        response.setMessage("");
        return  response;


    }

    private void confirmBooking(Booking booking){
        seatInventoryService.confirmSeats(booking.getShow().getId(), booking.getSeats().stream().map(Seat::getId).toList());
        booking.markConfirmed();
        bookingRepository.save(booking);
    }
}
