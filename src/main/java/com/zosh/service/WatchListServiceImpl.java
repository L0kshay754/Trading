package com.zosh.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zosh.model.Coin;
import com.zosh.model.User;
import com.zosh.model.WatchList;
import com.zosh.repository.WatchListRepository;

@Service
public class WatchListServiceImpl implements WatchListService{

	@Autowired
	private WatchListRepository watchListRepository;
	
	
	@Override
	public WatchList findUserWatchlist(Long userId) throws Exception {
		WatchList watchlist=watchListRepository.findByUserId(userId);
		if(watchlist==null) {
			throw new Exception("watchList not found");
		}
		return watchlist;
	}

	@Override
	public WatchList createWatchlist(User user) {
	    WatchList watchlist = new WatchList();
	    watchlist.setUser(user);

	    return watchListRepository.save(watchlist);
	}


	@Override
	public WatchList findById(Long id) throws Exception {
		Optional<WatchList> watchlistOptional=watchListRepository.findById(id);
		if(watchlistOptional.isEmpty()) {
			throw new Exception("watchlist is not found");
		}
		return watchlistOptional.get();
	}

	@Override
	public Coin addItemToWatchlist(Coin coin, User user)throws Exception {
	    WatchList watchList = watchListRepository.findUserWatchlist(user.getId());

	    if (watchList.getCoins().contains(coin)) {
	        watchList.getCoins().remove(coin);
	    } else {
	        watchList.getCoins().add(coin);
	    }

	    watchListRepository.save(watchList);
	    return coin;
	}


	
	
	

}
