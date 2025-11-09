package com.models.entity;

public class Product{
	private int productId;
	private String productName;
	private String description;
	private String unit;
	private double price;
	private int stockQuantity;
	private String category;
	public Product(int productId, String productName, String description, String unit, double price, int stockQuantity,
			String category) {
		this.productId = productId;
		this.productName = productName;
		this.description = description;
		this.unit = unit;
		this.price = price;
		this.stockQuantity = stockQuantity;
		this.category = category;
	}

	public Product(String productName, String description, String unit, double price, int stockQuantity,String category) {
		this.productName = productName;
		this.description = description;
		this.unit = unit;
		this.price = price;
		this.stockQuantity = stockQuantity;
		this.category = category;
	}
	
	public Product() {
	}

	public int getProductId() {
		return productId;
	}

	public void setProductid(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getUnit() {
		return unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getStockQuantity() {
		return stockQuantity;
	}

	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@Override
	public String toString() {
		return "Product [productid=" + productId + ", productName=" + productName + ", description=" + description
				+ ", unit=" + unit + ", price=" + price + ", stockQuantity=" + stockQuantity + ", category=" + category
				+ "]";
	}
	
}