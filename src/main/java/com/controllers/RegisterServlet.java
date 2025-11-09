package com.controllers;

import com.models.dao.CustomerDAO;
import com.models.entity.Customer;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "RegisterServlet", urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("Registration.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");
        String email = request.getParameter("email");
        String username = request.getParameter("username");
        String pass = request.getParameter("password");
        String verifyPass = request.getParameter("verifyPassword"); 
        String fullname = request.getParameter("fullname");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        try {
            CustomerDAO dao = new CustomerDAO();
            if (pass == null || pass.isEmpty() || !pass.equals(verifyPass)) {
                request.setAttribute("errorMsg", "Mật khẩu xác nhận không khớp!");
                request.getRequestDispatcher("Registration.jsp").forward(request, response);
                return;
            }
            
            if (pass.length() < 8) {
                request.setAttribute("errorMsg", "Mật khẩu phải có ít nhất 8 ký tự!");
                request.getRequestDispatcher("Registration.jsp").forward(request, response);
                return;
            }

            if (dao.emailExists(email)) {
                request.setAttribute("errorMsg", "Email này đã được sử dụng!");
                request.getRequestDispatcher("Registration.jsp").forward(request, response);
                return;
            }

            if (dao.usernameExists(username)) {
                request.setAttribute("errorMsg", "Tên đăng nhập này đã tồn tại!");
                request.getRequestDispatcher("Registration.jsp").forward(request, response);
                return;
            }

            Customer cust = new Customer(username, pass, fullname, email, phone, "active", address);

            dao.save(cust);

            request.setAttribute("successMsg", "Đăng ký tài khoản thành công!");
            request.getRequestDispatcher("Registration.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMsg", "Lỗi hệ thống: " + e.getMessage());
            request.getRequestDispatcher("Registration.jsp").forward(request, response);
        }
    }
}