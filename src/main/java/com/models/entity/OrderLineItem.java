package com.models.entity;
public class OrderLineItem{
	private int orderLineItemId;
	private int quantity;
	private double price;
	private double totalPrice;
	private Product product;
	public OrderLineItem(int orderLineItemId, int quantity, double price, double totalPrice, Product product) {
		this.orderLineItemId = orderLineItemId;
		this.quantity = quantity;
		this.price = price;
		this.totalPrice = totalPrice;
		this.product = product;
	}
	public OrderLineItem(int quantity, double price, double totalPrice, Product product) {
		this.quantity = quantity;
		this.price = price;
		this.totalPrice = totalPrice;
		this.product = product;
	}
	
	public OrderLineItem() {
	}
	public int getOrderLineItemId() {
		return orderLineItemId;
	}
	public void setOrderLineItemId(int orderLineItemId) {
		this.orderLineItemId = orderLineItemId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	@Override
	public String toString() {
		return "OrderLineItem [orderLineItemid=" + orderLineItemId + ", quantity=" + quantity + ", price=" + price
				+ ", totalPrice=" + totalPrice + ", product=" + product + "]";
	}

}