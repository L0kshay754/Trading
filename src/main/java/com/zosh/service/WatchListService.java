package com.zosh.service;

import com.zosh.model.Coin;
import com.zosh.model.User;
import com.zosh.model.WatchList;

public interface WatchListService {

	WatchList findUserWatchlist(Long userId) throws Exception;
	
	WatchList createWatchlist(User user);

	WatchList findById(Long id) throws Exception;
	
	Coin addItemToWatchlist(Coin coin , User user) throws Exception;
	
	
}
