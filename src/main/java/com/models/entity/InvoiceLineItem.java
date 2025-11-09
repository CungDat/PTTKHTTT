package com.models.entity;
public class InvoiceLineItem {
	private int invoiceLineItemId;
	private int quantity;
	private double price;
	private double totalPrice;
	private Product product;
	public InvoiceLineItem(int invoiceLineItemId, int quantity, double price, double totalPrice, Product product) {
		this.invoiceLineItemId = invoiceLineItemId;
		this.quantity = quantity;
		this.price = price;
		this.totalPrice = totalPrice;
		this.product = product;
	}
	public InvoiceLineItem(int quantity, double price, double totalPrice, Product product) {
		this.quantity = quantity;
		this.price = price;
		this.totalPrice = totalPrice;
		this.product = product;
	}
	public InvoiceLineItem() {
	}
	public int getInvoiceLineItemId() {
		return invoiceLineItemId;
	}
	public void setInvoiceLineItemId(int invoiceLineItemId) {
		this.invoiceLineItemId = invoiceLineItemId;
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
		return "InvoiceLineItem [invoiceLineItemid=" + invoiceLineItemId + ", quantity=" + quantity + ", price=" + price
				+ ", totalPrice=" + totalPrice + ", product=" + product + "]";
	}
	
}