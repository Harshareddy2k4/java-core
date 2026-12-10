package com.gut;

public class Product {
	// Required fields
	private String name;
	private double price;
	// Optional fields
	private String description;
	private String category;
	private double discount;
	private boolean freeshipping;
	private boolean stock;

	private Product(Productbuilder builder) {
		super();
		this.name = builder.name;
		this.price = builder.price;
		this.description = builder.description;
		this.category = builder.category;
		this.discount = builder.discount;
		this.freeshipping = builder.freeshipping;
		this.stock = builder.stock;
	}

	// setters and getters
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public double getDiscount() {
		return discount;
	}

	public void setDiscount(double discount) {
		this.discount = discount;
	}

	public boolean isFreeshipping() {
		return freeshipping;
	}

	public void setFreeshipping(boolean freeshipping) {
		this.freeshipping = freeshipping;
	}

	public boolean isStock() {
		return stock;
	}

	public void setStock(boolean stock) {
		this.stock = stock;
	}

	@Override
	public String toString() {
		return "Product [name=" + name + ", price=" + price + ", description=" + description + ", category=" + category
				+ ", discount=" + discount + ", freeshipping=" + freeshipping + ", stock=" + stock + "]";
	}

	public static class Productbuilder {
		// Required fields
		private String name;
		private double price;
		// Optional fields
		private String description;
		private String category;
		private double discount;
		private boolean freeshipping;
		private boolean stock;

		// public constructors for required fields
		public Productbuilder(String name, double price) {
			this.name = name;
			this.price = price;
		}

		// public setters for optional fields
		public Productbuilder setDescription(String description) {
			this.description = description;
			return this;
		}

		public Productbuilder setCategory(String category) {
			this.category = category;
			return this;
		}

		public Productbuilder setDiscount(double discount) {
			this.discount = discount;
			return this;
		}

		public Productbuilder setFreeshipping(boolean freeshipping) {
			this.freeshipping = freeshipping;
			return this;
		}

		public Productbuilder setStock(boolean stock) {
			this.stock = stock;
			return this;
		}

		public Product build() {
			return new Product(this);
		}

	}

}






