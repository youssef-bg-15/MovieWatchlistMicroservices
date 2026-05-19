package com.youssef.watchlistservice.feign;

import com.youssef.watchlistservice.model.MovieWrapper;
import com.youssef.watchlistservice.model.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("MOVIE-SERVICE")
public interface WatchlistInterface {
    @GetMapping("movie/generate")
    public ResponseEntity<List<Integer>> getMoviesForWatchlist
            (@RequestParam String genreName, @RequestParam Integer numMovies );

    @PostMapping("movie/getMovies")
    public ResponseEntity<List<MovieWrapper>> getMoviesFromId(@RequestBody List<Integer> movieIds);

    @PostMapping("movie/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses);

}
