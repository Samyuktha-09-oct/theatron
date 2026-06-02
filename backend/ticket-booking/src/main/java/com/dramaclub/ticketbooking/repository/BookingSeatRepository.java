// src/main/java/com/dramaclub/ticketbooking/repository/BookingSeatRepository.java
package com.dramaclub.ticketbooking.repository;

import com.dramaclub.ticketbooking.entity.BookingSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingSeatRepository extends JpaRepository<BookingSeat, Long> {
    List<BookingSeat> findByBookingId(Long bookingId);
    boolean existsBySeatIdAndBookingPaymentStatusNot(Long seatId, String paymentStatus);
}
