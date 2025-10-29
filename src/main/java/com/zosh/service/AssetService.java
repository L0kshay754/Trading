package com.zosh.service;

import java.util.List;

import com.zosh.model.Asset;
import com.zosh.model.Coin;
import com.zosh.model.User;

public interface AssetService {

	Asset createAsset(User user , Coin coin , double quantity);
	
	Asset getAssetById(Long assetId) throws Exception;
	
	Asset getAssetByUserIdAndId(Long userId , Long assetId);
	
	List<Asset> getUsersAssets(Long userId);
	
	Asset updateAsset(Long assetId , double quantity) throws Exception;
	
	//Asset findAssetByUserIdAndCoinId(Long userId , String coinId);

	Asset findAssetByUserIdAndCoinId(Long userId, Long coinId);

	void deleteAsset(Long assetId);


}
