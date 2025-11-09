package com.models.entity;

import java.util.Date;

public class OnlineOrder{
	private int onlineOrderId;
	private Date orderDate;
	private double totalPrice;
	private String status;
	public OnlineOrder(int onlineOrderId, Date orderDate, double totalPrice, String status) {
		this.onlineOrderId = onlineOrderId;
		this.orderDate = orderDate;
		this.totalPrice = totalPrice;
		this.status = status;
	}
	public OnlineOrder(Date orderDate, double totalPrice, String status) {
		this.orderDate = orderDate;
		this.totalPrice = totalPrice;
		this.status = status;
	}
	public int getOnlineOrderId() {
		return onlineOrderId;
	}
	public void setOnlineOrderId(int onlineOrderId) {
		this.onlineOrderId = onlineOrderId;
	}
	public Date getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "OnlineOrder [onlineOrderid=" + onlineOrderId + ", orderDate=" + orderDate + ", totalPrice=" + totalPrice
				+ ", status=" + status + "]";
	}
	
}