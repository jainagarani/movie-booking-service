package com.example.movie_booking_service.controller.show;

import com.example.movie_booking_service.dto.ShowResponse;
import com.example.movie_booking_service.entity.Show;
import com.example.movie_booking_service.service.ShowService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("api/v1/shows")
@Slf4j
public class ShowController {
    private final ShowService showService;


    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @Cacheable(value="showByCityMovieAndDate",
    key="#city+':'+#movie+':'+#date+':'#page+':'+#size")
    @GetMapping("/search")
    public ResponseEntity<Page<ShowResponse>> getShows(@RequestParam String city, @RequestParam String movie,
                                                       @RequestParam LocalDate date,
                                                      @RequestParam(defaultValue = "0") int page,
                                                      @RequestParam(defaultValue="10") int size){
        Page<ShowResponse> shows = showService.findByCityAndMovieAndDate(city, movie, date, page, size);
        return new ResponseEntity<>(shows, HttpStatus.OK);
    }
}
