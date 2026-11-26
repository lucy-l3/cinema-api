package com.lucy.cinema_api;

import java.util.List;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
public class BookingController {

    private final BookingRepository bookingRepository;
    private final SeatRepository seatRepository;
    private final ScreeningRepository screeningRepository;

    public BookingController(BookingRepository bookingRepository, SeatRepository seatRepository,
            ScreeningRepository screeningRepository) {
        this.bookingRepository = bookingRepository;
        this.seatRepository = seatRepository;
        this.screeningRepository = screeningRepository;
    }

    @GetMapping("/bookings")
    public List<Booking> getBookings() {
        return bookingRepository.findAll();
    }

    @PostMapping("/bookings")
    public String addBooking(@RequestBody Booking booking) {
        booking.setBookingDate(LocalDateTime.now());

        if (!seatRepository.existsById(booking.getSeatId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Seat does not exist. Please try again.");
        }

        if (!screeningRepository.existsById(booking.getScreeningId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Screening does not exist. Please try again.");
        }

        try {
            bookingRepository.save(booking);
            return "Booking Saved";
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Seat already booked for this screening.");
        }
    }
}