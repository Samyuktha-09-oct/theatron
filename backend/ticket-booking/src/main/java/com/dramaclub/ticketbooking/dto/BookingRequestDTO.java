// src/main/java/com/dramaclub/ticketbooking/dto/BookingRequestDTO.java
package com.dramaclub.ticketbooking.dto;

import java.util.List;

public class BookingRequestDTO {
    private Long performanceId;
    private String userEmail;
    private String userName;
    private String userPhone;
    private String userType;
    private List<SeatSelectionDTO> seatSelections;

    // Constructors
    public BookingRequestDTO() {}

    // Getters and Setters
    public Long getPerformanceId() { return performanceId; }
    public void setPerformanceId(Long performanceId) { this.performanceId = performanceId; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getUserPhone() { return userPhone; }
    public void setUserPhone(String userPhone) { this.userPhone = userPhone; }

    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }

    public List<SeatSelectionDTO> getSeatSelections() { return seatSelections; }
    public void setSeatSelections(List<SeatSelectionDTO> seatSelections) { this.seatSelections = seatSelections; }

    // Inner class for seat selection
    public static class SeatSelectionDTO {
        private Long seatId;
        private String ticketType;

        // Constructors
        public SeatSelectionDTO() {}

        public SeatSelectionDTO(Long seatId, String ticketType) {
            this.seatId = seatId;
            this.ticketType = ticketType;
        }

        // Getters and Setters
        public Long getSeatId() { return seatId; }
        public void setSeatId(Long seatId) { this.seatId = seatId; }

        public String getTicketType() { return ticketType; }
        public void setTicketType(String ticketType) { this.ticketType = ticketType; }
    }
}
