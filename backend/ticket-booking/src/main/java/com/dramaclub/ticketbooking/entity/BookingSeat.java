// src/main/java/com/dramaclub/ticketbooking/entity/BookingSeat.java
package com.dramaclub.ticketbooking.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "booking_seats")
public class BookingSeat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seat_id", nullable = false)
    private Seat seat;

    @Column(name = "ticket_type", nullable = false)
    private String ticketType; // ANNA_UNIVERSITY, OTHER_COLLEGE, GENERAL

    @Column(nullable = false)
    private BigDecimal price;

    // Constructors
    public BookingSeat() {}

    public BookingSeat(Booking booking, Seat seat, String ticketType, BigDecimal price) {
        this.booking = booking;
        this.seat = seat;
        this.ticketType = ticketType;
        this.price = price;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) { this.booking = booking; }

    public Seat getSeat() { return seat; }
    public void setSeat(Seat seat) { this.seat = seat; }

    public String getTicketType() { return ticketType; }
    public void setTicketType(String ticketType) { this.ticketType = ticketType; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
