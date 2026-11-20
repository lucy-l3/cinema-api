package com.lucy.cinema_api;

import jakarta.persistence.*;

@Entity
@Table(name = "seats")
public class Seats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seat_id")
    private Integer seatId;

    @Column(name = "seat_number")
    private Integer seatNumber;

    @Column(name = "seat_row")
    private Integer seatRow;

    @Column(name = "screen_number")
    private Integer screenNumber;

    public Seats() {
    }

    public Integer getSeatId() {
        return seatId;
    }

    public Integer getSeatNumber() {
        return seatNumber;
    }

    public Integer getSeatRow() {
        return seatRow;
    }

    public Integer getScreenNumber() {
        return screenNumber;
    }
}
