package com.example.movie_booking_service.service;

import com.example.movie_booking_service.dto.ShowResponse;
import com.example.movie_booking_service.entity.Show;
import com.example.movie_booking_service.repository.ShowRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
@Slf4j
public class ShowService {
    private final ShowRepository showRepository;


    public ShowService(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    public Page<ShowResponse> findByCityAndMovieAndDate(String city, String movie, LocalDate date, int pageNumber, int pageSize){
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("showTime").ascending());
        Page<Show> showPage = showRepository.findByCityAndMovieAndDate(city, movie, date, pageable);
        return showPage.map(this::mapToResponse);
    }

    private ShowResponse mapToResponse(Show show) {
        return new ShowResponse(
                show.getId(),
                show.getScreen().getTheatre().getName(),
                show.getScreen().getName(),
                show.getShowTime(),
                show.getMovie().getLanguage()
        );
    }
}
