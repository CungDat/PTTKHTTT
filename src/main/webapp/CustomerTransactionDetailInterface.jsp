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
    <h2>Customer Transaction Detail</h2>
    
    <div class="report-info">
        <p>Customer: ${requestScope.customerName}</p>
        <p>From ${requestScope.start} to ${requestScope.end}</p>
    </div>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Date</th>
                <th>Type</th>
                <th>Total Price</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${requestScope.historyList}" var="h">
                <tr>
                    <td>${h.transactionId}</td>
                    <td><fmt:formatDate value="${h.transactionDate}" pattern="dd/MM/yyyy"/></td>
                    <td>${h.transactionType}</td>
                    <td><fmt:formatNumber value="${h.totalPrice}" type="number" maxFractionDigits="0"/> VND</td>
                    <td>
                        <a href="report?action=transactionDetail&id=${h.transactionId}&type=${h.transactionType}">
                            ViewDetail
                        </a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>