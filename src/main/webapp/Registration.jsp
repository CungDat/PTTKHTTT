<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Registration Form</title>
    <style>
        body {
            background-color: #f0f0f0;
            font-family: Arial, sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            margin: 0;        
            height: 100vh;     
            width: 100vw;      
        }
        .form-container {
            background-color: #1a1a1a;
            color: #f5f5f5;
            padding: 40px 50px;
            width: 450px;
        }
        h2 {
            text-align: center;
            font-size: 1.8rem;
            margin: 0 0 40px 0;
            letter-spacing: 1px;
        }
        .form-group {
            margin-bottom: 25px;
            position: relative;
        }
        .form-group label {
            display: block;
            font-size: 0.9rem;
            color: #aaa;
            margin-bottom: 8px;
        }
        .form-group input {
            width: 100%;
            background-color: transparent;
            border: none;
            border-bottom: 1px solid #777;
            color: #fff;
            padding: 8px 0;
            font-size: 1rem;
        }
        .form-group input:focus {
            outline: none;
            border-bottom-color: #fff;
        }
        .btn-submit {
            background-color: transparent;
            color: #ddd;
            border: 1px solid #ddd;
            padding: 10px 25px;
            cursor: pointer;
            font-size: 0.9rem;
            margin-top: 20px;
        }
        .btn-submit:hover {
            background-color: #fff;
            color: #1a1a1a;
        }
        .error { color: #ff6b6b; font-weight: bold; text-align: center; margin-bottom: 20px;}
        .success { color: #6bff6b; font-weight: bold; text-align: center; margin-bottom: 20px;}
    </style>
</head>
<body>
    
    <div class="form-container">
        <form action="register" method="POST">
            <h2>REGISTRATION FORM</h2>

            <c:if test="${not empty requestScope.errorMsg}">
                <p class="error">${requestScope.errorMsg}</p>
            </c:if>
            <c:if test="${not empty requestScope.successMsg}">
                <p class="success">${requestScope.successMsg}</p>
            </c:if>

            <div class="form-group">
                <label for="fullname">Name</label>
                <input type="text" id="fullname" name="fullname" required>
            </div>
            <div class="form-group">
                <label for="email">Email</label>
                <input type="email" id="email" name="email" required>
            </div>
            <div class="form-group">
                <label for="phone">PhoneNumber</label>
                <input type="text" id="phone" name="phone">
            </div>
            <div class="form-group">
                <label for="username">UserName</label>
                <input type="text" id="username" name="username" required>
            </div>
            <div class="form-group">
                <label for="password">Password (8+ characters)</label>
                <input type="password" id="password" name="password" required>
            </div>
            <div class="form-group">
                <label for="verifyPassword">Verification Password</label>
                <input type="password" id="verifyPassword" name="verifyPassword" required>
            </div>
            <div class="form-group">
                <label for="address">Address</label>
                <input type="text" id="address" name="address">
            </div>

            <button type"submit" class="btn-submit">Register</button>
        </form>
    </div>

</body>
</html>