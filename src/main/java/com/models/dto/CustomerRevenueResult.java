package com.models.dto;
public class CustomerRevenueResult{
	private String customerName;
	private Double totalRevenue;
	private int customerId;
	
	public CustomerRevenueResult(String customerName, Double totalRevenue, int customerId) {
		this.customerName = customerName;
		this.totalRevenue = totalRevenue;
		this.customerId = customerId;
	}
	
	public CustomerRevenueResult() {
	}

	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public Double getTotalRevenue() {
		return totalRevenue;
	}
	public void setTotalRevenue(Double totalRevenue) {
		this.totalRevenue = totalRevenue;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	@Override
	public String toString() {
		return "CustomerRevenueResult [customerName=" + customerName + ", totalRevenue=" + totalRevenue
				+ ", customerID=" + customerId + "]";
	}
}