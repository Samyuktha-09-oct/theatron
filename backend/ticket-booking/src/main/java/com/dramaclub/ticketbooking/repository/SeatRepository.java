package com.dramaclub.ticketbooking.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.dramaclub.ticketbooking.entity.Seat;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByPerformanceId(Long performanceId);
    List<Seat> findByPerformanceIdAndStatus(Long performanceId, String status);
    Optional<Seat> findByPerformanceIdAndSeatNumber(Long performanceId, String seatNumber);
    
    @Query("SELECT s FROM Seat s WHERE s.id IN :seatIds AND s.status = 'AVAILABLE'")
    List<Seat> findAvailableSeatsByIds(@Param("seatIds") List<Long> seatIds);
    
    @Modifying
    @Query("UPDATE Seat s SET s.status = 'RESERVED', s.reservedUntil = :reservedUntil WHERE s.id IN :seatIds AND s.status = 'AVAILABLE'")
    int reserveSeats(@Param("seatIds") List<Long> seatIds, @Param("reservedUntil") LocalDateTime reservedUntil);
    
    @Modifying
    @Query("UPDATE Seat s SET s.status = 'BOOKED', s.reservedUntil = NULL WHERE s.id IN :seatIds")
    int bookSeats(@Param("seatIds") List<Long> seatIds);
    
    @Modifying
    @Query("UPDATE Seat s SET s.status = 'AVAILABLE', s.reservedUntil = NULL WHERE s.reservedUntil < :now AND s.status = 'RESERVED'")
    int releaseExpiredReservations(@Param("now") LocalDateTime now);
}