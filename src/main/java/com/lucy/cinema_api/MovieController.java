package com.lucy.cinema_api;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/* this is the class that talks to the outside world
 * It decides which URL does what (@GetMapping("/movies"))
 * , asks the repo for data, and returns it. 
 * Spring converts the Movie objects to JSON automatically
 * It never touches SQL, and it shouldnt */
@RestController
public class MovieController {

    private final MovieRepository movieRepository;

    public MovieController(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @GetMapping("/movies")
    public List<Movie> getMovies() {
        return movieRepository.findAll();
    }
}
