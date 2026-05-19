package com.youssef.watchlistservice.controller;

import com.youssef.watchlistservice.model.MovieWrapper;
import com.youssef.watchlistservice.model.WatchlistDto;
import com.youssef.watchlistservice.model.Response;
import com.youssef.watchlistservice.service.WatchlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("watchlist")
public class WatchlistController {

    @Autowired
    WatchlistService watchlistService;

    @PostMapping("create")
    public ResponseEntity<String> createWatchlist(@RequestBody WatchlistDto watchlistDto){
        return watchlistService.createWatchlist(watchlistDto.getGenreName(), watchlistDto.getNumMovies(), watchlistDto.getTitle());
    }

    @PostMapping("get/{id}")
    public ResponseEntity<List<MovieWrapper>> getWatchlistMovies(@PathVariable Integer id){
        return watchlistService.getWatchlistMovies(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitWatchlist(@PathVariable Integer id, @RequestBody List<Response> responses){
        return watchlistService.calculateResult(id, responses);
    }


}
