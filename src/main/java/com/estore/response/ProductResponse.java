package com.estore.response;

public class ProductResponse {
	
		private Long id;
		private String title;
		private String description;
		private int price;
		private int discountedPrice;
		private int quantity;
		
		public ProductResponse(Long id, String title, String description, int price, int discountedPrice,
				int quantity) {
			
			this.id = id;
			this.title = title;
			this.description = description;
			this.price = price;
			this.discountedPrice = discountedPrice;
			this.quantity = quantity;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public int getPrice() {
			return price;
		}

		public void setPrice(int price) {
			this.price = price;
		}

		public int getDiscountedPrice() {
			return discountedPrice;
		}

		public void setDiscountedPrice(int discountedPrice) {
			this.discountedPrice = discountedPrice;
		}

		public int getQuantity() {
			return quantity;
		}

		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}
		
		

}
