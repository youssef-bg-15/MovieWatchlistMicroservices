package com.youssef.movieservice.dao;


import com.youssef.movieservice.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieDao extends JpaRepository<Movie, Integer> {

    List<Movie> findByGenre(String genre);

    @Query(value = "SELECT m.id FROM movie m Where m.genre=:genre ORDER BY RANDOM() LIMIT :numM", nativeQuery = true)
    List<Integer> findRandomMoviesByGenre(String genre, int numM);
}
