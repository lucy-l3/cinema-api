package com.lucy.cinema_api;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private Integer bookingId;

    @Column(name = "screening_id")
    private Integer screeningId;

    @Column(name = "seat_id")
    private Integer seatId;

    @Column(name = "customer_name")
    private String customerName;

    @Column(name = "booking_date")
    private LocalDateTime bookingDate;

    public Booking() {
    }

    public Integer getBookingId() {
        return bookingId;
    }

    public Integer getScreeningId() {
        return screeningId;
    }

    public Integer getSeatId() {
        return seatId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDateTime now) {
        bookingDate = now;
    }
}
