package com.zosh.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zosh.model.WatchList;

public interface WatchListRepository extends JpaRepository<WatchList, Long>{

//	WatchList findByUserId(Long id);
	WatchList findByUserId(Long userId);

	WatchList findUserWatchlist(Long id);


	
	
	
}
