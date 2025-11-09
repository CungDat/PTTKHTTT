package com.models.entity;

import java.util.Date;

public class Receipt{
	private int receiptId;
	private Date transactionDate;
	private double totalPrice;
	private String paymentMethod;
	public Receipt(int receiptId, Date transactionDate, double totalPrice, String paymentMethod) {
		this.receiptId = receiptId;
		this.transactionDate = transactionDate;
		this.totalPrice = totalPrice;
		this.paymentMethod = paymentMethod;
	}
	
	public Receipt(Date transactionDate, double totalPrice, String paymentMethod) {
		this.transactionDate = transactionDate;
		this.totalPrice = totalPrice;
		this.paymentMethod = paymentMethod;
	}
	
	
	public int getReceiptId() {
		return receiptId;
	}

	public void setReceiptid(int receiptId) {
		this.receiptId = receiptId;
	}

	public Date getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}

	public double getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	@Override
	public String toString() {
		return "Receipt [receiptid=" + receiptId + ", transactionDate=" + transactionDate + ", totalPrice=" + totalPrice
				+ ", paymentMethod=" + paymentMethod + "]";
	}
	
}