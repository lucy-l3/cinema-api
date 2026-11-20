package com.lucy.cinema_api;

import jakarta.persistence.*;

@Entity
@Table(name = "screenings")
public class Screening {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "screening_id")
    private Integer screeningId;

    @Column(name = "movie_id")
    private Integer movieId;

    @Column(name = "screen_number")
    private Integer screenNumber;

    @Column(name = "start_time")
    private String startTime;

    private String price;

    public Screening() {
    }

    public Integer getScreeningId() {
        return screeningId;
    }

    public Integer getMovieId() {
        return movieId;
    }

    public Integer getScreenNumber() {
        return screenNumber;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getPrice() {
        return price;
    }
}
