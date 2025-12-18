package com.example.movie_booking_service.service.booking;

import com.example.movie_booking_service.domain.common.PaymentResult;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PaymentService {

    public PaymentResult processPayment(Long bookingId,
                                        BigDecimal amount,
                                        String method){
        return PaymentResult.SUCCESS;

    }
}
