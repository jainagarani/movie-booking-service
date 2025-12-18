package com.example.movie_booking_service.service.booking;

import com.example.movie_booking_service.repository.ShowSeatRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Service
public class SeatInventoryServiceImpl implements SeatInventoryService{

    private final RedisTemplate<String, String> redisTemplate;

    private final ShowSeatRepository showSeatRepository;

    private static final Duration LOCK_TTL = Duration.ofMinutes(5);

    public SeatInventoryServiceImpl(RedisTemplate<String, String> redisTemplate, ShowSeatRepository showSeatRepository) {
        this.redisTemplate = redisTemplate;
        this.showSeatRepository = showSeatRepository;
    }

    @Override
    @Transactional
    public void lockSeats(Long bookingId, Long showId, List<Long> seatIds) {
        for(Long seatId: seatIds){
            String key = lockKey(showId, seatId);
            Boolean acquired = redisTemplate.opsForValue()
                    .setIfAbsent(key, bookingId.toString(), LOCK_TTL);
            if(Boolean.FALSE.equals(acquired)){
               // throw new SeatUnavailableException(seatId)
            }
        }

    }

    @Override
    @Transactional
    public void confirmSeats(Long showId, List<Long> seatIds) {
        showSeatRepository.markSeatsConfirmed(showId, seatIds);
        seatIds.forEach(seatId -> redisTemplate.delete(lockKey(showId,seatId)));

    }

    @Override
    @Transactional
    public void releaseSeats(Long showId, List<Long> seatIds) {
        showSeatRepository.releaseSeats(showId, seatIds);
        seatIds.forEach(seatId -> redisTemplate.delete(lockKey(showId,seatId)));

    }

    private String lockKey(Long showId, Long seatId){
        return "seat-lock:"+showId+":"+seatId;
    }
}
