package com.example.movie_booking_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ShowResponse {
    private Long showId;
    private String theatreName;
    private String screenName;
    private LocalDateTime showTime;
    private String language;
}
