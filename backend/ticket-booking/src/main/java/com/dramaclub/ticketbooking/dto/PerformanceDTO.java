// src/main/java/com/dramaclub/ticketbooking/dto/PerformanceDTO.java
package com.dramaclub.ticketbooking.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class PerformanceDTO {
    private Long id;
    private Long playId;
    private String playTitle;
    private LocalDate performanceDate;
    private LocalTime performanceTime;
    private Integer totalSeats;
    private Integer availableSeats;

    // Constructors
    public PerformanceDTO() {}

    public PerformanceDTO(Long id, Long playId, String playTitle, LocalDate performanceDate, LocalTime performanceTime, Integer totalSeats, Integer availableSeats) {
        this.id = id;
        this.playId = playId;
        this.playTitle = playTitle;
        this.performanceDate = performanceDate;
        this.performanceTime = performanceTime;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPlayId() { return playId; }
    public void setPlayId(Long playId) { this.playId = playId; }

    public String getPlayTitle() { return playTitle; }
    public void setPlayTitle(String playTitle) { this.playTitle = playTitle; }

    public LocalDate getPerformanceDate() { return performanceDate; }
    public void setPerformanceDate(LocalDate performanceDate) { this.performanceDate = performanceDate; }

    public LocalTime getPerformanceTime() { return performanceTime; }
    public void setPerformanceTime(LocalTime performanceTime) { this.performanceTime = performanceTime; }

    public Integer getTotalSeats() { return totalSeats; }
    public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }

    public Integer getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(Integer availableSeats) { this.availableSeats = availableSeats; }
}
