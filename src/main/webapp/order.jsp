<%@ page language="java" %>
<%
    if (session.getAttribute("adminEmail") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Order Management</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h2>Order Management</h2>

<form method="post" action="<%= request.getContextPath() %>/OrderServlet">

  
  <!--   Dress Type:
    <select name="dressType">
        <option>Shirt</option>
        <option>Pant</option>
    </select><br><br> -->
    
    Customer ID:
<input type="number" name="customer_id" required><br><br>
    
	
	Ordered Date:
    <input type="date" name="order_date" required><br><br>
    
    Delivery Date:
    <input type="date" name="delivery_date" required><br><br>

    Total Amount:
    <input type="number" step="0.01" name="total_price" required><br><br>

    Advance Paid:
    <input type="number" step="0.01" name="advance_paid" required><br><br>
    
    
    Order status:
	<select name="order_status">
    <option value="yet to deliver" selected>Yet to Deliver</option>
    <option value="delivered">Delivered</option>
	</select>

    

    <button type="submit">Save Order</button>
</form>

<%
    if ("1".equals(request.getParameter("success"))) {
%>
    <p style="color:green;">Order saved successfully!</p>
<%
    } else if ("1".equals(request.getParameter("error"))) {
%>
    <p style="color:red;">Error saving order</p>
<%
    }
%>

<br>
<a href="dashboard.jsp">Back to Dashboard</a>

</body>
</html>
