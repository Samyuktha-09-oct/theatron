// src/main/java/com/dramaclub/ticketbooking/service/EmailService.java
package com.dramaclub.ticketbooking.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    public void sendBookingConfirmation(String toEmail, String subject, String content) {
        // TODO: Implement email sending logic
        // You can use Spring Boot Mail starter for this
    }
}
