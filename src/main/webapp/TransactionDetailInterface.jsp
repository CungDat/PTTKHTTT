<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Transaction Detail</title>
    <link rel="stylesheet" type="text/css" href="<c:url value='/css/style.css' />">
</head>
<body>
    <h2>Transaction Detail</h2>
    
    <div class="report-info">
        <p>ID: ${requestScope.transactionId}</p>
    </div>
    
    <table>
        <thead>
            <tr>
                <th>Name</th>
                <th>Quantity</th>
                <th>Price</th>
                <th>Total Price</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${requestScope.productList}" var="item">
                <tr>
                    <td>${item.product.productName}</td>
                    <td>${item.quantity}</td>
                    <td><fmt:formatNumber value="${item.price}" type="number" maxFractionDigits="0"/> VND</td>
                    <td><fmt:formatNumber value="${item.quantity * item.price}" type="number" maxFractionDigits="0"/> VND</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>