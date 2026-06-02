// src/main/java/com/dramaclub/ticketbooking/dto/PlayDTO.java
package com.dramaclub.ticketbooking.dto;

import java.math.BigDecimal;

public class PlayDTO {
    private Long id;
    private String title;
    private String description;
    private String imageUrl;
    private String duration;
    private String genre;
    private BigDecimal basePrice;

    // Constructors
    public PlayDTO() {}

    public PlayDTO(Long id, String title, String description, String imageUrl, String duration, String genre, BigDecimal basePrice) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.duration = duration;
        this.genre = genre;
        this.basePrice = basePrice;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public BigDecimal getBasePrice() { return basePrice; }
    public void setBasePrice(BigDecimal basePrice) { this.basePrice = basePrice; }
}
