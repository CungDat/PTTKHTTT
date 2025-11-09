package com.models.entity;
public class Customer{
	private int customerid;
	private String username;
	private String password;
	private String fullname;
	private String email;
	private String phoneNumber;
	private String status;
	private String address;
	public Customer(int customerid, String username, String password, String fullname, String email, String phoneNumber,
			String status, String address) {
		this.customerid = customerid;
		this.username = username;
		this.password = password;
		this.fullname = fullname;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.status = status;
		this.address = address;
	}
	public Customer(String username, String password, String fullname, String email, String phoneNumber,
			String status, String address) {
		this.username = username;
		this.password = password;
		this.fullname = fullname;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.status = status;
		this.address = address;
	}
	public int getCustomerid() {
		return customerid;
	}
	public void setCustomerid(int customerid) {
		this.customerid = customerid;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Customer [customerid=" + customerid + ", username=" + username + ", password=" + password
				+ ", fullname=" + fullname + ", email=" + email + ", phoneNumber=" + phoneNumber + ", status=" + status
				+ "]";
	}
	
}