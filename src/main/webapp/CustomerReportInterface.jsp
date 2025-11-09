<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Customer Report</title>
    <link rel="stylesheet" type="text/css" href="<c:url value='/css/style.css' />">
</head>
<body>
    <h2>Customer Report By Revenue</h2>
    
    <form action="report" method="POST" class="report-form">
        <input type="date" name="inStartDate" value="${requestScope.start}" required>
        <span>→</span>
        <input type="date" name="inEndDate" value="${requestScope.end}" required>
        <button type="submit" class="btn-black">View</button>
    </form>
    
    <hr>

    <c:if test="${not empty requestScope.listResult}">
        <table>
            <thead>
                <tr>
                    <th>Customer ID</th>
                    <th>Customer Name</th>
                    <th>Total Revenue</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${requestScope.listResult}" var="r">
                    <tr>
                        <td>${r.customerId}</td>
                        <td>${r.customerName}</td>
                        <td><fmt:formatNumber value="${r.totalRevenue}" type="number" maxFractionDigits="0"/> VND</td>
                        <td>
                            <c:url var="detailUrl" value="report">
                                <c:param name="action" value="customerHistory"/>
                                <c:param name="id" value="${r.customerId}"/>
                                <c:param name="name" value="${r.customerName}"/>
                                <c:param name="start" value="${requestScope.start}"/>
                                <c:param name="end" value="${requestScope.end}"/>
                            </c:url>
                            <a href="${detailUrl}">ViewDetail</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>
</body>
</html>