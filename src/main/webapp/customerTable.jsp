<%@ page language="java" %>
<%@ page import="java.util.*, com.tailoring.model.CustomerReport" %>

<%
    if (session.getAttribute("adminEmail") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Customer Order Summary</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h2>Customer Order Summary</h2>

<table border="1" cellpadding="8">
<tr>
    <th>CustomerID</th>
    <th>Name</th>
    <th>Phone</th>
    <th>Waist</th>
    <th>Hip</th>
    <th>Shoulder</th>
    <th>Sleeve</th>
    <th>Order Date</th>
    <th>Delivery Date</th>
    <th>Total</th>
    <th>Advance</th>
    <th>Balance</th>
    <th>Status</th>
    <th>Update</th>
</tr>

<%
List<CustomerReport> list = (List<CustomerReport>) request.getAttribute("customerList");

if (list != null) {
    for (CustomerReport c : list) {
%>

<tr>
<td><%= c.getCustomerId() %></td>
<td><%= c.getName() %></td>
<td><%= c.getPhone() %></td>

<td><%= c.getWaist() %></td>
<td><%= c.getHip() %></td>
<td><%= c.getShoulder() %></td>
<td><%= c.getSleeve() %></td>

<td><%= c.getOrderDate() %></td>
<td><%= c.getDeliveryDate() %></td>

<td><%= c.getTotalAmount() %></td>
<td><%= c.getAdvancePaid() %></td>
<td><%= c.getBalanceAmount() %></td>

<td>
<form action="<%= request.getContextPath() %>/UpdateOrderStatusServlet" method="post">
	<input type="hidden" name="order_id"
    	   value="<%= c.getOrderId() %>">


<select name="status">
    <option value="yet to deliver"
        <%= "yet to deliver".equals(c.getStatus()) ? "selected" : "" %>>
        Yet to Deliver
    </option>

    <option value="delivered"
        <%= "delivered".equals(c.getStatus()) ? "selected" : "" %>>
        Delivered
    </option>
</select>

</td>

<td>
    <button type="submit">Update</button>
</form>
</td>

</tr>

<%
    }
}
%>

</table>

<br>
<a href="dashboard.jsp">Back to Dashboard</a>

</body>
</html>
