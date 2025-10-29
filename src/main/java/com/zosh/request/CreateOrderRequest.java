package com.zosh.request;

import com.zosh.domain.OrderType;

import lombok.Data;

@Data
public class CreateOrderRequest {

	private Long coinId;
	private double quantity;
	private OrderType orderType;
	
	
	public Long getCoinId() {
		return coinId;
	}
	public void setCoinId(Long coinId) {
		this.coinId = coinId;
	}
	public double getQuantity() {
		return quantity;
	}
	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}
	public OrderType getOrderType() {
		return orderType;
	}
	public void setOrderType(OrderType orderType) {
		this.orderType = orderType;
	}
	
	
	
}
