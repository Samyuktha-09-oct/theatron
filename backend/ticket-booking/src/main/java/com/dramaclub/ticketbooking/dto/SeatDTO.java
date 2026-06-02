// src/main/java/com/dramaclub/ticketbooking/dto/SeatDTO.java
package com.dramaclub.ticketbooking.dto;

public class SeatDTO {
    private Long id;
    private String seatNumber;
    private String seatRow;
    private String seatSection;
    private String status;

    // Constructors
    public SeatDTO() {}

    public SeatDTO(Long id, String seatNumber, String seatRow, String seatSection, String status) {
        this.id = id;
        this.seatNumber = seatNumber;
        this.seatRow = seatRow;
        this.seatSection = seatSection;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }

    public String getSeatRow() { return seatRow; }
    public void setSeatRow(String seatRow) { this.seatRow = seatRow; }

    public String getSeatSection() { return seatSection; }
    public void setSeatSection(String seatSection) { this.seatSection = seatSection; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
