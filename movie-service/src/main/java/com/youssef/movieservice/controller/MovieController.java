package com.youssef.movieservice.controller;


import com.youssef.movieservice.model.Movie;
import com.youssef.movieservice.model.MovieWrapper;
import com.youssef.movieservice.model.Response;
import com.youssef.movieservice.service.MovieService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("movie")
public class MovieController {

    @Autowired
    MovieService movieService;

    @Autowired
    Environment environment;

    @GetMapping("allMovies")
    public ResponseEntity<List<Movie>> getAllMovies(){
        return movieService.getAllMovies();
    }

    @GetMapping("genre/{genre}")
    public ResponseEntity<List<Movie>> getMoviesByGenre(@PathVariable String genre){
        return movieService.getMoviesByGenre(genre);
    }

    @PostMapping("add")
    public ResponseEntity<String> addMovie(@RequestBody Movie movie){
        return  movieService.addMovie(movie);
    }

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getMoviesForWatchlist
            (@RequestParam String genreName, @RequestParam Integer numMovies ){
        return movieService.getMoviesForWatchlist(genreName, numMovies);
    }

    @PostMapping("getMovies")
    public ResponseEntity<List<MovieWrapper>> getMoviesFromId(@RequestBody List<Integer> movieIds){
        System.out.println(environment.getProperty("local.server.port"));
        return movieService.getMoviesFromId(movieIds);
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses)
    {
        return movieService.getScore(responses);
    }


    // generate
    // getMovies (movieId)
    // getScore

}
