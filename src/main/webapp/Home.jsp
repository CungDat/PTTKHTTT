<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Supermarket</title>
    <style>
        body { 
            font-family: Arial, sans-serif; 
            background-color: #f4f4f4;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 80vh;
            text-align: center;
        }
        .container {
            width: 90%;
            max-width: 600px;
            padding: 50px;
            border: 1px solid #ddd;
            background-color: #fff;
            box-shadow: 0 4px 12px rgba(0,0,0,0.05);
        }
        h1 {
            font-size: 3rem;
            font-weight: 700;
            color: #222;
            margin: 0;
        }
        p {
            color: #666;
            font-size: 1rem;
            margin-top: 10px;
        }
        .btn-register {
            display: inline-block;
            background-color: #222;
            color: white;
            padding: 10px 20px;
            border: none;
            border-radius: 5px;
            font-weight: 600;
            text-decoration: none;
            margin-top: 20px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>SUPERMARKET</h1>
        <p>Don't have an account? Sign up now!</p>
        
        <a href="register" class="btn-register">MemberRegister</a>
    </div>
</body>
</html>