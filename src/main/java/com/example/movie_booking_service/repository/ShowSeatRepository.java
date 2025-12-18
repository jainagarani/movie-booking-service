package com.example.movie_booking_service.repository;

import com.example.movie_booking_service.entity.ShowSeat;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long> {

    @Modifying
    @Transactional
    @Query("""
            update ShowSeat ss
            set ss.seatStatus = com.example.movie_booking_service.domain.common.SeatStatus.LOCKED
            where ss.show.id =:showId
            and ss.seat.id in :seatIds
            and ss.seatStatus =com.example.movie_booking_service.domain.common.SeatStatus.AVAILABLE
            """)
    int lockSeats(Long showId, List<Long> seatIds);

    @Modifying
    @Transactional
    @Query("""
            update ShowSeat ss
            set ss.seatStatus =com.example.movie_booking_service.domain.common.SeatStatus.BOOKED
            where ss.show.id =:showId
            and ss.seat.id in :seatIds
            """)
    void markSeatsConfirmed(Long showId, List<Long> seatIds);

    @Modifying
    @Query("""
            update ShowSeat ss
            set ss.seatStatus =com.example.movie_booking_service.domain.common.SeatStatus.AVAILABLE
            where ss.show.id =:showId
            and ss.seat.id in :seatIds
            """)
    void releaseSeats(Long showId, List<Long> seatIds);
}
