package com.models.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.Date;
import java.util.List;
import com.models.dto.*;
import com.models.entity.*;
import com.utils.DAO;
public class ReportDAO{
	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;
	private void closeRes() {
		try {
			if(conn !=null) conn.close();
			if(ps != null) ps.close();
			if(rs != null) rs.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	public List<TransactionSummary> getCustomerTransactionHistory(int customerId, Date startDate, Date endDate){
		List<TransactionSummary> list = new ArrayList<TransactionSummary>();
		String queryString= "SELECT 'Online' AS transactionType, onlineOrderId AS ID, orderDate AS Date, totalPrice FROM OnlineOrder " + 
                "WHERE customerId = ? AND orderDate BETWEEN ? AND ? " +
                "UNION ALL "+
                "SELECT 'Offline' AS transactionType, receiptId AS ID, transactionDate AS Date, totalPrice FROM Receipt "+ 
                "WHERE customerid = ? AND transactionDate BETWEEN ? AND ? "+
                "ORDER BY Date DESC";
		try {
			conn = new DAO().connection();
			ps = conn.prepareStatement(queryString);
			ps.setInt(1, customerId);
			ps.setDate(2, startDate);
			ps.setDate(3, endDate);
			ps.setInt(4, customerId);
			ps.setDate(5, startDate);
			ps.setDate(6, endDate);
			rs = ps.executeQuery();
			while(rs.next()) {
				TransactionSummary dto = new TransactionSummary();
				dto.setTransactionType(rs.getString("transactionType"));
				dto.setTransactionID(rs.getInt("ID"));
                dto.setTransactionDate(rs.getDate("Date"));
                dto.setTotalPrice(rs.getDouble("totalPrice"));
                list.add(dto);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			closeRes();
		}
		return list;
	}
	public List<CustomerRevenueResult> getCustomerRevenueResult(Date startDate,Date endDate){
		List<CustomerRevenueResult> list = new ArrayList<CustomerRevenueResult>();
		String query = "SELECT T.customerId, C.fullName, SUM(T.Total) AS TotalRevenue " +
	               "FROM ( " +
	               "    SELECT customerId, totalPrice AS Total FROM OnlineOrder WHERE orderDate BETWEEN ? AND ? " +
	               "    UNION ALL " +
	               "    SELECT customerId, totalPrice AS Total FROM Receipt WHERE transactionDate BETWEEN ? AND ? " +
	               ") AS T " +
	               "JOIN Customer C ON T.customerId = C.customerId " + 
	               "GROUP BY T.customerId, C.fullName " +
	               "ORDER BY TotalRevenue DESC";
		try {
			conn = new DAO().connection();
			ps = conn.prepareStatement(query);
			ps.setDate(1, startDate);
			ps.setDate(2, endDate);
			ps.setDate(3, startDate);
			ps.setDate(4, endDate);
			rs = ps.executeQuery();
			while(rs.next()) {
				CustomerRevenueResult dto = new CustomerRevenueResult();
				dto.setCustomerId(rs.getInt("customerId"));
				dto.setCustomerName(rs.getString("fullName"));
				dto.setTotalRevenue(rs.getDouble("TotalRevenue"));
				list.add(dto);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			closeRes();
		}
		return list;
	}
	public List<OrderLineItem> getProductsInOrder(int orderId){
		List<OrderLineItem> list = new ArrayList<OrderLineItem>();
		String queryString = "SELECT * FROM OrderLineItem o JOIN Product p ON o.productId = p.productId WHERE o.onlineOrderId = ?";
		try {
			conn = new DAO().connection();
			ps = conn.prepareStatement(queryString);
			ps.setInt(1, orderId);
			rs = ps.executeQuery();
			while(rs.next()) {
				Product p = new Product();
				p.setProductName(rs.getString("productName"));
				p.setUnit(rs.getString("unit"));
				
				OrderLineItem o = new OrderLineItem();
				o.setQuantity(rs.getInt("quantity"));
				o.setPrice(rs.getDouble("price"));
				o.setProduct(p);
				list.add(o);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			closeRes();
		}
		return list;
	}
	public List<InvoiceLineItem> getProductsInReceipt(int receiptId){
		List<InvoiceLineItem> list = new ArrayList<>();
        String query = "SELECT * FROM InvoiceLineItem i JOIN Product p ON i.productID = p.productID WHERE i.receiptID = ?";
        try {
            conn = new DAO().connection();
            ps = conn.prepareStatement(query);
            ps.setInt(1, receiptId);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                Product p = new Product();
                p.setProductName(rs.getString("productName"));
                p.setUnit(rs.getString("unit"));

                InvoiceLineItem ili = new InvoiceLineItem();
                ili.setQuantity(rs.getInt("quantity"));
                ili.setPrice(rs.getDouble("price"));
                ili.setProduct(p);
                list.add(ili);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeRes();
        }
        return list;
	}
}