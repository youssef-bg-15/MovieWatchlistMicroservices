package com.youssef.movieservice.service;


import com.youssef.movieservice.dao.MovieDao;
import com.youssef.movieservice.model.Movie;
import com.youssef.movieservice.model.MovieWrapper;
import com.youssef.movieservice.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieService {
    @Autowired
    MovieDao movieDao;

    public ResponseEntity<List<Movie>> getAllMovies() {
        try {
            return new ResponseEntity<>(movieDao.findAll(), HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Movie>> getMoviesByGenre(String genre) {
        try {
            return new ResponseEntity<>(movieDao.findByGenre(genre),HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<String> addMovie(Movie movie) {
        movieDao.save(movie);
        return new ResponseEntity<>("success",HttpStatus.CREATED);
    }

    public ResponseEntity<List<Integer>> getMoviesForWatchlist(String genreName, Integer numMovies) {
        List<Integer> movies = movieDao.findRandomMoviesByGenre(genreName, numMovies);
        return new ResponseEntity<>(movies, HttpStatus.OK);
    }

    public ResponseEntity<List<MovieWrapper>> getMoviesFromId(List<Integer> movieIds) {
        List<MovieWrapper> wrappers = new ArrayList<>();
        List<Movie> movies = new ArrayList<>();

        for(Integer id : movieIds){
            movies.add(movieDao.findById(id).get());
        }

        for(Movie movie : movies){
            MovieWrapper wrapper = new MovieWrapper();
            wrapper.setId(movie.getId());
            wrapper.setTitle(movie.getTitle());
            wrapper.setDirector(movie.getDirector());
            wrapper.setMainActor(movie.getMainActor());
            wrapper.setCountry(movie.getCountry());
            wrapper.setLanguage(movie.getLanguage());
            wrappers.add(wrapper);
        }

        return new ResponseEntity<>(wrappers, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {


        int watched = 0;

        for(Response response : responses){
            if(response.getResponse().equalsIgnoreCase("watched"))
                watched++;
        }
        return new ResponseEntity<>(watched, HttpStatus.OK);
    }
}
