package com.youssef.watchlistservice.service;

import com.youssef.watchlistservice.dao.WatchlistDao;
import com.youssef.watchlistservice.feign.WatchlistInterface;
import com.youssef.watchlistservice.model.MovieWrapper;
import com.youssef.watchlistservice.model.Watchlist;
import com.youssef.watchlistservice.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WatchlistService {

    @Autowired
    WatchlistDao watchlistDao;

    @Autowired
    WatchlistInterface watchlistInterface;


    public ResponseEntity<String> createWatchlist(String genre, int numM, String title) {

        List<Integer> movies = watchlistInterface.getMoviesForWatchlist(genre, numM).getBody();
        Watchlist watchlist = new Watchlist();
        watchlist.setTitle(title);
        watchlist.setMovieIds(movies);
        watchlistDao.save(watchlist);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);

    }

    public ResponseEntity<List<MovieWrapper>> getWatchlistMovies(Integer id) {
          Watchlist watchlist = watchlistDao.findById(id).get();
          List<Integer> movieIds = watchlist.getMovieIds();
          ResponseEntity<List<MovieWrapper>> movies = watchlistInterface.getMoviesFromId(movieIds);
          return movies;

    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        ResponseEntity<Integer> score = watchlistInterface.getScore(responses);
        return score;
    }
}
