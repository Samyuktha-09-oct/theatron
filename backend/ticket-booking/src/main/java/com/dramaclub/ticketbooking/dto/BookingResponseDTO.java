// src/main/java/com/dramaclub/ticketbooking/dto/BookingResponseDTO.java
package com.dramaclub.ticketbooking.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class BookingResponseDTO {
    private Long bookingId;
    private String playTitle;
    private LocalDateTime performanceDateTime;
    private String userName;
    private String userEmail;
    private List<String> seats;
    private BigDecimal totalAmount;
    private String bookingStatus;
    private String paymentStatus;

    // Constructors
    public BookingResponseDTO() {}

    public BookingResponseDTO(Long bookingId, String playTitle, LocalDateTime performanceDateTime, String userName, String userEmail, List<String> seats, BigDecimal totalAmount, String bookingStatus, String paymentStatus) {
        this.bookingId = bookingId;
        this.playTitle = playTitle;
        this.performanceDateTime = performanceDateTime;
        this.userName = userName;
        this.userEmail = userEmail;
        this.seats = seats;
        this.totalAmount = totalAmount;
        this.bookingStatus = bookingStatus;
        this.paymentStatus = paymentStatus;
    }

    // Getters and Setters
    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }

    public String getPlayTitle() { return playTitle; }
    public void setPlayTitle(String playTitle) { this.playTitle = playTitle; }

    public LocalDateTime getPerformanceDateTime() { return performanceDateTime; }
    public void setPerformanceDateTime(LocalDateTime performanceDateTime) { this.performanceDateTime = performanceDateTime; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public List<String> getSeats() { return seats; }
    public void setSeats(List<String> seats) { this.seats = seats; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
}
