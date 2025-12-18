package com.example.movie_booking_service.repository;

import com.example.movie_booking_service.entity.Show;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.time.LocalDate;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {

    @Query("""
            select s 
            from show s 
            join s.movie m
            join s.screen sc
            join sc.theatre t
            where LOWER(t.city) = LOWER(:city)
            and
            LOWER(m.title) = LOWER(:movieTitle)
            and
            s.showDate = (:showDate)
            """)
    Page<Show> findByCityAndMovieAndDate(@Param("city") String city,
                                         @Param("movieTitle") String movieTitle,
                                         @Param("showDate")
                                         LocalDate showDate, Pageable pageable);

}
