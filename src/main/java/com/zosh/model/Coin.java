package com.zosh.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Data
//@AllArgsConstructor
//@NoArgsConstructor
//@Table(name = "coins")


public class Coin {

	

	    @Id
	    @JsonProperty("id")
	    private Long id;

	    @JsonProperty("symbol")
	    private String symbol;
	    
	    @JsonProperty("name")	    
	    private String name;
	    
	    @JsonProperty("image")
	    private String image;

	    @JsonProperty("current_Price")
	    private Double currentPrice;
	    
	    @JsonProperty("market_cap")
	    private Long marketCap;
	    
	    @JsonProperty("market_cap_rank")
	    private Integer marketCapRank;
	    
	    @JsonProperty("fully_diluted_valuation")
	    private Long fullyDilutedValuation;
	    
	    @JsonProperty("total_volume")
	    private Long totalVolume;
	    
	    @JsonProperty("high_24h")
	    private Double high24h;
	    
	    @JsonProperty("low_24h")
	    private Double low24h;
	    
	    @JsonProperty("price_change_24h")
	    private Double priceChange24h;
	    
	    @JsonProperty("price_change_percentage_24h")
	    private Double priceChangePercentage24h;
	    
	    @JsonProperty("market_cap_change_24h")
	    private Long marketCapChange24h;
	    
	    @JsonProperty("market_cap_change_percentage_24h")
	    private Double marketCapChangePercentage24h;
	    
	    @JsonProperty("circulating_supply")
	    private Double circulatingSupply;
	    
	    @JsonProperty("total_supply")
	    private Long totalSupply;
	    
	    @JsonProperty("max_supply")
	    private Double maxSupply;
	    
	    @JsonProperty("ath")
	    private Double ath;
	    
	    @JsonProperty("ath_change_percentage")
	    private Double athChangePercentage;
	    
	    @JsonProperty("ath_date")
	    private LocalDateTime athDate;
	    
	    @JsonProperty("atl")
	    private Double atl;
	    
	    @JsonProperty("atl_change_percentage")
	    private Double atlChangePercentage;
	    
	    @JsonProperty("atl_date")
	    private LocalDateTime atlDate;

	    
	    //@Column(columnDefinition = "TEXT")
	    @JsonProperty("roi")
	    @JsonIgnore
	    private String roi; // kept as String since it's null/complex object in CoinGecko

	    @JsonProperty("last_updated")
	    private LocalDateTime lastUpdated;

	    // Getters and Setters
	    public Long getId() {
	        return id;
	    }
	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getSymbol() {
	        return symbol;
	    }
	    public void setSymbol(String symbol) {
	        this.symbol = symbol;
	    }

	    public String getName() {
	        return name;
	    }
	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getImage() {
	        return image;
	    }
	    public void setImage(String image) {
	        this.image = image;
	    }

	    public Double getCurrentPrice() {
	        return currentPrice;
	    }
	    public void setCurrentPrice(Double currentPrice) {
	        this.currentPrice = currentPrice;
	    }

	    public Long getMarketCap() {
	        return marketCap;
	    }
	    public void setMarketCap(Long marketCap) {
	        this.marketCap = marketCap;
	    }

	    public Integer getMarketCapRank() {
	        return marketCapRank;
	    }
	    public void setMarketCapRank(Integer marketCapRank) {
	        this.marketCapRank = marketCapRank;
	    }

	    public Long getFullyDilutedValuation() {
	        return fullyDilutedValuation;
	    }
	    public void setFullyDilutedValuation(Long fullyDilutedValuation) {
	        this.fullyDilutedValuation = fullyDilutedValuation;
	    }

	    public Long getTotalVolume() {
	        return totalVolume;
	    }
	    public void setTotalVolume(Long totalVolume) {
	        this.totalVolume = totalVolume;
	    }

	    public Double getHigh24h() {
	        return high24h;
	    }
	    public void setHigh24h(Double high24h) {
	        this.high24h = high24h;
	    }

	    public Double getLow24h() {
	        return low24h;
	    }
	    public void setLow24h(Double low24h) {
	        this.low24h = low24h;
	    }

	    public Double getPriceChange24h() {
	        return priceChange24h;
	    }
	    public void setPriceChange24h(Double priceChange24h) {
	        this.priceChange24h = priceChange24h;
	    }

	    public Double getPriceChangePercentage24h() {
	        return priceChangePercentage24h;
	    }
	    public void setPriceChangePercentage24h(Double priceChangePercentage24h) {
	        this.priceChangePercentage24h = priceChangePercentage24h;
	    }

	    public Long getMarketCapChange24h() {
	        return marketCapChange24h;
	    }
	    public void setMarketCapChange24h(Long marketCapChange24h) {
	        this.marketCapChange24h = marketCapChange24h;
	    }

	    public Double getMarketCapChangePercentage24h() {
	        return marketCapChangePercentage24h;
	    }
	    public void setMarketCapChangePercentage24h(Double marketCapChangePercentage24h) {
	        this.marketCapChangePercentage24h = marketCapChangePercentage24h;
	    }

	    public Double getCirculatingSupply() {
	        return circulatingSupply;
	    }
	    public void setCirculatingSupply(Double circulatingSupply) {
	        this.circulatingSupply = circulatingSupply;
	    }

	    public Long getTotalSupply() {
	        return totalSupply;
	    }
	    public void setTotalSupply(long l) {
	        this.totalSupply = l;
	    }

	    public Double getMaxSupply() {
	        return maxSupply;
	    }
	    public void setMaxSupply(Double maxSupply) {
	        this.maxSupply = maxSupply;
	    }

	    public Double getAth() {
	        return ath;
	    }
	    public void setAth(Double ath) {
	        this.ath = ath;
	    }

	    public Double getAthChangePercentage() {
	        return athChangePercentage;
	    }
	    public void setAthChangePercentage(Double athChangePercentage) {
	        this.athChangePercentage = athChangePercentage;
	    }

	    public LocalDateTime getAthDate() {
	        return athDate;
	    }
	    public void setAthDate(LocalDateTime athDate) {
	        this.athDate = athDate;
	    }

	    public Double getAtl() {
	        return atl;
	    }
	    public void setAtl(Double atl) {
	        this.atl = atl;
	    }

	    public Double getAtlChangePercentage() {
	        return atlChangePercentage;
	    }
	    public void setAtlChangePercentage(Double atlChangePercentage) {
	        this.atlChangePercentage = atlChangePercentage;
	    }

	    public LocalDateTime getAtlDate() {
	        return atlDate;
	    }
	    public void setAtlDate(LocalDateTime atlDate) {
	        this.atlDate = atlDate;
	    }

	    public String getRoi() {
	        return roi;
	    }
	    public void setRoi(String roi) {
	        this.roi = roi;
	    }

	    public LocalDateTime getLastUpdated() {
	        return lastUpdated;
	    }
	    public void setLastUpdated(LocalDateTime lastUpdated) {
	        this.lastUpdated = lastUpdated;
	    }
		public void setId(String asText) {
			// TODO Auto-generated method stub
			
		}
	}


