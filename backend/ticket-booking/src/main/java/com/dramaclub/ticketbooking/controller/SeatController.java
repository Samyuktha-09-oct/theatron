// src/main/java/com/dramaclub/ticketbooking/controller/SeatController.java
package com.dramaclub.ticketbooking.controller;

import com.dramaclub.ticketbooking.dto.SeatDTO;
import com.dramaclub.ticketbooking.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/seats")
@CrossOrigin(origins = "http://localhost:3000")
public class SeatController {

    @Autowired
    private SeatService seatService;

    @GetMapping("/performance/{performanceId}")
    public ResponseEntity<List<SeatDTO>> getSeatsByPerformance(@PathVariable Long performanceId) {
        return ResponseEntity.ok(seatService.getSeatsByPerformance(performanceId));
    }

    @PostMapping("/reserve")
    public ResponseEntity<?> reserveSeats(@RequestBody List<Long> seatIds) {
        return seatService.reserveSeats(seatIds);
    }
}
