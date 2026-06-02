package com.dramaclub.ticketbooking.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dramaclub.ticketbooking.dto.BookingRequestDTO;
import com.dramaclub.ticketbooking.dto.BookingResponseDTO;
import com.dramaclub.ticketbooking.entity.Booking;
import com.dramaclub.ticketbooking.entity.BookingSeat;
import com.dramaclub.ticketbooking.entity.Performance;
import com.dramaclub.ticketbooking.entity.Seat;
import com.dramaclub.ticketbooking.entity.User;
import com.dramaclub.ticketbooking.repository.BookingRepository;
import com.dramaclub.ticketbooking.repository.BookingSeatRepository;
import com.dramaclub.ticketbooking.repository.PerformanceRepository;
import com.dramaclub.ticketbooking.repository.SeatRepository;
import com.dramaclub.ticketbooking.repository.UserRepository;

@Service
@Transactional
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PerformanceRepository performanceRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private BookingSeatRepository bookingSeatRepository;

    public BookingResponseDTO createBooking(BookingRequestDTO bookingRequest) {
        try {
            System.out.println("🟡 Starting REAL booking process...");
            
            // 1. Find or create user
            User user = userRepository.findByEmail(bookingRequest.getUserEmail())
                    .orElseGet(() -> createNewUser(bookingRequest));

            // 2. Get performance
            Performance performance = performanceRepository.findById(bookingRequest.getPerformanceId())
                    .orElseThrow(() -> new RuntimeException("Performance not found with id: " + bookingRequest.getPerformanceId()));

            System.out.println("✅ Found performance: " + performance.getPlay().getTitle());

            // 3. Calculate total amount
            BigDecimal totalAmount = calculateTotalAmount(bookingRequest, performance);

            // 4. Create booking
            Booking booking = new Booking(performance, user, totalAmount);
            booking.setPaymentStatus("COMPLETED");
            booking.setPaymentReference("REF_" + System.currentTimeMillis());

            Booking savedBooking = bookingRepository.save(booking);
            System.out.println("💾 Booking saved to database with ID: " + savedBooking.getId());

            // 5. Create booking seats and update seat status
            List<BookingSeat> bookingSeats = new ArrayList<>();
            List<String> seatNumbers = new ArrayList<>();

            for (BookingRequestDTO.SeatSelectionDTO selection : bookingRequest.getSeatSelections()) {
                System.out.println("🟡 Processing seat: " + selection.getSeatId());
                
                // Find the seat
                Seat seat = findSeatForBooking(selection, performance.getId());
                
                if (seat == null) {
                    throw new RuntimeException("Seat not found: " + selection.getSeatId());
                }

                // Check if seat is available
                if (!"AVAILABLE".equals(seat.getStatus())) {
                    throw new RuntimeException("Seat " + seat.getSeatNumber() + " is not available. Current status: " + seat.getStatus());
                }

                BigDecimal seatPrice = calculateSeatPrice(selection.getTicketType(), performance.getPlay().getBasePrice());
                
                BookingSeat bookingSeat = new BookingSeat(savedBooking, seat, selection.getTicketType(), seatPrice);
                bookingSeats.add(bookingSeat);
                seatNumbers.add(seat.getSeatNumber());

                // Update seat status to BOOKED
                seat.setStatus("BOOKED");
                seat.setReservedUntil(null);
                Seat updatedSeat = seatRepository.save(seat);
                System.out.println("💾 Seat updated in database: " + updatedSeat.getSeatNumber() + " -> " + updatedSeat.getStatus());
            }

            // Save all booking seats
            List<BookingSeat> savedBookingSeats = bookingSeatRepository.saveAll(bookingSeats);
            System.out.println("💾 Booking seats saved to database: " + savedBookingSeats.size() + " seats");

            // 6. Update performance available seats
            int seatsBooked = bookingRequest.getSeatSelections().size();
            performance.setAvailableSeats(performance.getAvailableSeats() - seatsBooked);
            Performance updatedPerformance = performanceRepository.save(performance);
            System.out.println("💾 Performance updated in database. Available seats: " + updatedPerformance.getAvailableSeats());

            // 7. Prepare response
            BookingResponseDTO response = createBookingResponse(savedBooking, seatNumbers);
            System.out.println("✅ REAL booking completed and saved to database!");
            
            return response;

        } catch (Exception e) {
            System.out.println("❌ REAL booking failed: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Booking failed: " + e.getMessage(), e);
        }
    }

    private Seat findSeatForBooking(BookingRequestDTO.SeatSelectionDTO selection, Long performanceId) {
        Object seatId = selection.getSeatId();
        
        // Try to parse as Long first
        if (seatId instanceof Long) {
            return seatRepository.findById((Long) seatId).orElse(null);
        } 
        // If it's a String, try different approaches
        else if (seatId instanceof String) {
            String seatIdStr = (String) seatId;
            
            // Try to parse as Long from string
            try {
                Long id = Long.parseLong(seatIdStr);
                return seatRepository.findById(id).orElse(null);
            } catch (NumberFormatException e) {
                // If it's not a number, try to find by seat number
                return seatRepository.findByPerformanceIdAndSeatNumber(performanceId, seatIdStr).orElse(null);
            }
        }
        return null;
    }

    private User createNewUser(BookingRequestDTO bookingRequest) {
        User newUser = new User(
                bookingRequest.getUserEmail(),
                bookingRequest.getUserName(),
                "defaultPassword123",
                bookingRequest.getUserPhone(),
                bookingRequest.getUserType()
        );
        newUser.setRole("USER");
        User savedUser = userRepository.save(newUser);
        System.out.println("💾 New user saved to database: " + savedUser.getEmail());
        return savedUser;
    }

    private BigDecimal calculateTotalAmount(BookingRequestDTO bookingRequest, Performance performance) {
        BigDecimal total = BigDecimal.ZERO;
        for (BookingRequestDTO.SeatSelectionDTO selection : bookingRequest.getSeatSelections()) {
            BigDecimal seatPrice = calculateSeatPrice(selection.getTicketType(), performance.getPlay().getBasePrice());
            total = total.add(seatPrice);
        }
        System.out.println("💰 Total amount calculated: " + total);
        return total;
    }

    private BigDecimal calculateSeatPrice(String ticketType, BigDecimal basePrice) {
        BigDecimal price;
        switch (ticketType.toUpperCase()) {
            case "ANNA_UNIVERSITY":
                price = new BigDecimal("100");
                break;
            case "OTHER_COLLEGE":
                price = new BigDecimal("150");
                break;
            case "GENERAL":
                price = new BigDecimal("200");
                break;
            default:
                price = basePrice;
        }
        return price;
    }

    private BookingResponseDTO createBookingResponse(Booking booking, List<String> seatNumbers) {
        LocalDateTime performanceDateTime = LocalDateTime.of(
                booking.getPerformance().getPerformanceDate(),
                booking.getPerformance().getPerformanceTime()
        );

        return new BookingResponseDTO(
                booking.getId(),
                booking.getPerformance().getPlay().getTitle(),
                performanceDateTime,
                booking.getUser().getName(),
                booking.getUser().getEmail(),
                seatNumbers,
                booking.getTotalAmount(),
                booking.getBookingStatus(),
                booking.getPaymentStatus()
        );
    }
}