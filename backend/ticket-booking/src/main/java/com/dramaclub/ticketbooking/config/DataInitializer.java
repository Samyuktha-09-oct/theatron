// src/main/java/com/dramaclub/ticketbooking/config/DataInitializer.java
package com.dramaclub.ticketbooking.config;

import com.dramaclub.ticketbooking.entity.*;
import com.dramaclub.ticketbooking.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private PlayRepository playRepository;

    @Autowired
    private PerformanceRepository performanceRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initialize sample data if no plays exist
        if (playRepository.count() == 0) {
            initializeSampleData();
        }
    }

    private void initializeSampleData() {
        // Create plays
        Play outlier = new Play(
            "Outlier",
            "A gripping play about human emotions and boundaries.",
            "/images/outlier.png",
            "1 Hour",
            "Drama",
            new BigDecimal("200")
        );

        Play ulleVeliya = new Play(
            "Ulle Veliya", 
            "A lighthearted Tamil play full of humor and warmth.",
            "/images/ulle-veliya.png",
            "1 Hour",
            "Comedy",
            new BigDecimal("200")
        );

        playRepository.saveAll(Arrays.asList(outlier, ulleVeliya));

        // Create performances
        Performance outlierPerformance = new Performance(
            outlier,
            LocalDate.of(2025, 10, 23),
            LocalTime.of(18, 0),
            300
        );

        Performance ulleVeliyaPerformance = new Performance(
            ulleVeliya,
            LocalDate.of(2025, 10, 23),
            LocalTime.of(20, 0),
            300
        );

        performanceRepository.saveAll(Arrays.asList(outlierPerformance, ulleVeliyaPerformance));

        // Create seats for both performances
        createSeatsForPerformance(outlierPerformance);
        createSeatsForPerformance(ulleVeliyaPerformance);
    }

    private void createSeatsForPerformance(Performance performance) {
        String[] rowLetters = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O"};
        
        for (String row : rowLetters) {
            for (int col = 1; col <= 10; col++) {
                // Left section
                Seat leftSeat = new Seat(performance, row + col, row, "LEFT");
                seatRepository.save(leftSeat);
                
                // Right section  
                Seat rightSeat = new Seat(performance, row + col, row, "RIGHT");
                seatRepository.save(rightSeat);
            }
        }
    }
}
