package com.estore.response;

public class OrderResponse {
		private Long id;
		private String orderStatus;
		private int totalPrice;
		
		
		public OrderResponse(Long id, String orderStatus, int totalPrice) {
		
			this.id = id;
			this.orderStatus = orderStatus;
			this.totalPrice = totalPrice;
		}


		public Long getId() {
			return id;
		}


		public void setId(Long id) {
			this.id = id;
		}


		public String getOrderStatus() {
			return orderStatus;
		}


		public void setOrderStatus(String orderStatus) {
			this.orderStatus = orderStatus;
		}


		public int getTotalPrice() {
			return totalPrice;
		}


		public void setTotalPrice(int totalPrice) {
			this.totalPrice = totalPrice;
		}
		
		
}
