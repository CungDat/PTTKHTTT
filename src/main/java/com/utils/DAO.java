package com.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DAO{
	public Connection connection() throws Exception{
		String user = "root";
		String password = "123456";
		String url = "jdbc:mysql://localhost:3306/supermarketdb?useSSL=false";
		Class.forName("com.mysql.cj.jdbc.Driver"); 
		Connection conn = DriverManager.getConnection(url, user, password);
		return conn;
	}
}