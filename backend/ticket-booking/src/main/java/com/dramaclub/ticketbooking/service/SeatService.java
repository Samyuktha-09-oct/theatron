// src/main/java/com/dramaclub/ticketbooking/service/SeatService.java
package com.dramaclub.ticketbooking.service;

import com.dramaclub.ticketbooking.dto.SeatDTO;
import com.dramaclub.ticketbooking.entity.Seat;
import com.dramaclub.ticketbooking.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class SeatService {

    @Autowired
    private SeatRepository seatRepository;

    public List<SeatDTO> getSeatsByPerformance(Long performanceId) {
        return seatRepository.findByPerformanceId(performanceId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ResponseEntity<?> reserveSeats(List<Long> seatIds) {
        // Check if seats are available
        List<Seat> availableSeats = seatRepository.findAvailableSeatsByIds(seatIds);
        
        if (availableSeats.size() != seatIds.size()) {
            return ResponseEntity.badRequest().body("Some seats are not available");
        }

        // Reserve seats for 10 minutes
        LocalDateTime reservedUntil = LocalDateTime.now().plusMinutes(10);
        int updated = seatRepository.reserveSeats(seatIds, reservedUntil);
        
        if (updated == seatIds.size()) {
            return ResponseEntity.ok().body("Seats reserved successfully");
        } else {
            return ResponseEntity.badRequest().body("Failed to reserve seats");
        }
    }

    public void confirmSeatBooking(List<Long> seatIds) {
        seatRepository.bookSeats(seatIds);
    }

    public void releaseSeats(List<Long> seatIds) {
        List<Seat> seats = seatRepository.findAllById(seatIds);
        for (Seat seat : seats) {
            if ("RESERVED".equals(seat.getStatus())) {
                seat.setStatus("AVAILABLE");
                seat.setReservedUntil(null);
            }
        }
        seatRepository.saveAll(seats);
    }

    // Release expired reservations every minute
    @Scheduled(fixedRate = 60000) // 1 minute
    public void releaseExpiredReservations() {
        int released = seatRepository.releaseExpiredReservations(LocalDateTime.now());
    }

    private SeatDTO convertToDTO(Seat seat) {
        return new SeatDTO(
                seat.getId(),
                seat.getSeatNumber(),
                seat.getSeatRow(),
                seat.getSeatSection(),
                seat.getStatus()
        );
    }
}
