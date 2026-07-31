package com.estore.response;

public class CartResponse {
		
	private Long id;
	private int totalItems;
	private int TotalPrice;
	
	
	public CartResponse(Long id, int totalItems, int totalPrice) {
		
		this.id = id;
		this.totalItems = totalItems;
		TotalPrice = totalPrice;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public int getTotalItems() {
		return totalItems;
	}


	public void setTotalItems(int totalItems) {
		this.totalItems = totalItems;
	}


	public int getTotalPrice() {
		return TotalPrice;
	}


	public void setTotalPrice(int totalPrice) {
		TotalPrice = totalPrice;
	}
	
	
}
