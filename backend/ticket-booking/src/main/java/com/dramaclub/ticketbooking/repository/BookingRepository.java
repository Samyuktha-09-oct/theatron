// src/main/java/com/dramaclub/ticketbooking/repository/BookingRepository.java
package com.dramaclub.ticketbooking.repository;

import com.dramaclub.ticketbooking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserEmail(String email);
    List<Booking> findByPerformanceId(Long performanceId);
}
