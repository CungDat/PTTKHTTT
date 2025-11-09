package com.models.dto;

import java.util.Date;

public class TransactionSummary{
	private int transactionId;
	private Date transactionDate;
	private String transactionType;
	private double totalPrice;
	public TransactionSummary(int transactionId, Date transactionDate, String transactionType, double totalPrice) {
		this.transactionId = transactionId;
		this.transactionDate = transactionDate;
		this.transactionType = transactionType;
		this.totalPrice = totalPrice;
	}
	
	public TransactionSummary() {
	}

	public int getTransactionId() {
		return transactionId;
	}
	public void setTransactionID(int transactionId) {
		this.transactionId = transactionId;
	}
	public Date getTransactionDate() {
		return transactionDate;
	}
	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}
	public String getTransactionType() {
		return transactionType;
	}
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	@Override
	public String toString() {
		return "TransactionSummary [transactionID=" + transactionId + ", transactionDate=" + transactionDate
				+ ", transactionType=" + transactionType + ", totalPrice=" + totalPrice + "]";
	}
}