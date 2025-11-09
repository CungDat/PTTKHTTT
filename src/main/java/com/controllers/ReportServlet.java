package com.controllers;

import com.models.dao.ReportDAO;
import com.models.dto.CustomerRevenueResult;
import com.models.dto.TransactionSummary;
import com.models.entity.InvoiceLineItem;
import com.models.entity.OrderLineItem;
import java.io.IOException;
import java.sql.Date;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet(name = "ReportServlet", urlPatterns = {"/report"})
public class ReportServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8"); 
        String action = request.getParameter("action");
        ReportDAO dao = new ReportDAO();
        try {
            if (action == null) {
                request.getRequestDispatcher("SelectReportInterface.jsp").forward(request, response);
                return; 
            }
            switch (action) {
                case "customerReport":
                    request.getRequestDispatcher("CustomerReportInterface.jsp").forward(request, response);
                    break;
                case "customerHistory":
                    int customerId = Integer.parseInt(request.getParameter("id"));
                    String customerName = request.getParameter("name");
                    String startDateStr = request.getParameter("start");
                    String endDateStr = request.getParameter("end");
                    java.sql.Date sqlStartDate = java.sql.Date.valueOf(startDateStr);
                    java.sql.Date sqlEndDate = java.sql.Date.valueOf(endDateStr);
                    List<TransactionSummary> historyList = dao.getCustomerTransactionHistory(customerId, sqlStartDate, sqlEndDate);
                    request.setAttribute("historyList", historyList);
                    request.setAttribute("customerName", customerName);
                    request.setAttribute("start", startDateStr);
                    request.setAttribute("end", endDateStr);
                    request.getRequestDispatcher("CustomerTransactionDetailInterface.jsp").forward(request, response);
                    break;
                case "transactionDetail":
                    int transactionId = Integer.parseInt(request.getParameter("id")); 
                    String transactionType = request.getParameter("type"); 
                    if (transactionType != null && transactionType.equals("Online")) {
                        List<OrderLineItem> list = dao.getProductsInOrder(transactionId);
                        request.setAttribute("productList", list);
                    } else if (transactionType != null && transactionType.equals("Offline")) {
                        List<InvoiceLineItem> list = dao.getProductsInReceipt(transactionId);
                        request.setAttribute("productList", list);
                    }
                    request.setAttribute("transactionId", transactionId); 
                    request.getRequestDispatcher("TransactionDetailInterface.jsp").forward(request, response);
                    break;
                    
                default:
                    request.getRequestDispatcher("SelectReportInterface.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {       
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");
        try {
            String startDateStr = request.getParameter("inStartDate");
            String endDateStr = request.getParameter("inEndDate");
            java.sql.Date sqlStartDate = java.sql.Date.valueOf(startDateStr);
            java.sql.Date sqlEndDate = java.sql.Date.valueOf(endDateStr);
            ReportDAO dao = new ReportDAO();
            List<CustomerRevenueResult> list = dao.getCustomerRevenueResult(sqlStartDate, sqlEndDate);
            request.setAttribute("listResult", list); 
            request.setAttribute("start", startDateStr);
            request.setAttribute("end", endDateStr);
            request.getRequestDispatcher("CustomerReportInterface.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}