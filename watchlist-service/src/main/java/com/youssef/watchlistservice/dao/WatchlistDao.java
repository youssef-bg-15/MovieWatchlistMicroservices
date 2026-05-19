package com.youssef.watchlistservice.dao;


import com.youssef.watchlistservice.model.Watchlist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WatchlistDao extends JpaRepository<Watchlist,Integer> {
}
