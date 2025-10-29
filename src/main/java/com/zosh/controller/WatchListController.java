package com.zosh.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zosh.model.Coin;
import com.zosh.model.User;
import com.zosh.model.WatchList;
import com.zosh.service.CoinService;
import com.zosh.service.UserService;
import com.zosh.service.WatchListService;

@RestController
@RequestMapping("api/watchlist")
public class WatchListController {
	
	@Autowired
	private WatchListService watchListService;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private CoinService coinService;

	
	@GetMapping("/user")
	public ResponseEntity<WatchList> getUserWatchlist(@RequestHeader("Authorization")String jwt) throws Exception{
		
		User user=userService.findUserProfileByJwt(jwt);
		WatchList watchList=watchListService.findUserWatchlist(user.getId());
		
		return ResponseEntity.ok(watchList);
	}
	
	@GetMapping("/{watchlistId}")
	public ResponseEntity<WatchList> getWatchlistById(@PathVariable Long wathclistId) throws Exception{
		WatchList watchList=watchListService.findById(wathclistId);
		return ResponseEntity.ok(watchList);
		
	}
	
	@PatchMapping("/add/coin/{coinid}")
	public ResponseEntity<Coin> additemToWatchlist(@RequestHeader("Authorization")String jwt ,@PathVariable Long coinId) throws Exception{
		User user=userService.findUserProfileByJwt(jwt);
		Coin coin=coinService.findById(coinId);
		Coin addedCoin=watchListService.addItemToWatchlist(coin, user);
		return ResponseEntity.ok(addedCoin);
	}
	
	
}
