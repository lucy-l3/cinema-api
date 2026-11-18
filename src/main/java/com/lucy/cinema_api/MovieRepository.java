package com.lucy.cinema_api;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

    // Spring generates methods like findAll() and save()
}
