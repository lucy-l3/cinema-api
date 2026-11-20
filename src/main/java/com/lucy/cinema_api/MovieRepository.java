package com.lucy.cinema_api;

import org.springframework.data.jpa.repository.JpaRepository;

/* the class that talks to the database. its an interface with no code
 * in it, because by extending JpaRepository<Movie,Integer> you tell 
 * Spring "generate the database methods for movies. whose ID
 * is an integer". I get findall(), save(), findById() and deleteById(),
 * for free. this replaces the PreparedStatement and ResultSet
 * code that would be written in plain JDBC */
public interface MovieRepository extends JpaRepository<Movie, Integer> {

    // Spring generates methods like findAll() and save()
}
