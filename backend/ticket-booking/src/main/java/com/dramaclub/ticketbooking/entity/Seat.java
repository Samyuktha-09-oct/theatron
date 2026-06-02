// src/main/java/com/dramaclub/ticketbooking/entity/Seat.java
package com.dramaclub.ticketbooking.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "seats")
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "performance_id", nullable = false)
    private Performance performance;

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;

    @Column(name = "seat_row", nullable = false)
    private String seatRow;

    @Column(name = "seat_section", nullable = false)
    private String seatSection;

    @Column(nullable = false)
    private String status = "AVAILABLE"; // AVAILABLE, RESERVED, BOOKED

    @Column(name = "reserved_until")
    private LocalDateTime reservedUntil;

    // Constructors
    public Seat() {}

    public Seat(Performance performance, String seatNumber, String seatRow, String seatSection) {
        this.performance = performance;
        this.seatNumber = seatNumber;
        this.seatRow = seatRow;
        this.seatSection = seatSection;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Performance getPerformance() { return performance; }
    public void setPerformance(Performance performance) { this.performance = performance; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }

    public String getSeatRow() { return seatRow; }
    public void setSeatRow(String seatRow) { this.seatRow = seatRow; }

    public String getSeatSection() { return seatSection; }
    public void setSeatSection(String seatSection) { this.seatSection = seatSection; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getReservedUntil() { return reservedUntil; }
    public void setReservedUntil(LocalDateTime reservedUntil) { this.reservedUntil = reservedUntil; }
}
