package com.example.movie_booking_service.repository;

import com.example.movie_booking_service.entity.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long> {

    @Modifying
    @Query("""
            update showseat ss
            set ss.seatStatus ='LOCKED'
            where ss.show.id =:showId
            and ss.seat.id in :seatIds
            and ss.seatStatus ='AVAILABLE'
            """)
    int lockSeats(Long showId, List<Long> seatIds);

    @Modifying
    @Query("""
            update showseat ss
            set ss.seatStatus ='BOOKED'
            where ss.show.id =:showId
            and ss.seat.id in :seatIds        
            """)
    void markSeatsConfirmed(Long showId, List<Long> seatIds);

    @Modifying
    @Query("""
            update showseat ss
            set ss.seatStatus ='AVAILABLE'
            where ss.show.id =:showId
            and ss.seat.id in :seatIds
            """)
    void releaseSeats(Long showId, List<Long> seatIds);
}
