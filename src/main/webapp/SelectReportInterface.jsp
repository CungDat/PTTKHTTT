<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Select Report</title>
    <link rel="stylesheet" type="text/css" href="<c:url value='/css/style.css' />">
</head>
<body>
    <h2>Please select Report</h2>
    
    <ul class="report-list">
        <li><a href="report?action=customerReport">Customer Report by Revenue</a></li>
        <li><a href="report?action=revenueReport">Revenue Report</a></li>
        <li><a href="report?action=productReport">Product Report</a></li>
    </ul>
</body>
</html>