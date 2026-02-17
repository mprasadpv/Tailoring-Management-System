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
    <title>Customer Entry</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h2>Customer Entry Form</h2>

<form action="<%= request.getContextPath() %>/CustomerServlet" method="post">

    Name:
    <input type="text" name="name" required><br><br>
    
    Address:
    <textarea name="address" rows="3" required></textarea><br><br>

    Phone:
    <input type="text" name="phone" required><br><br>

    <button type="submit">Save Customer</button>
</form>

<%
    if ("1".equals(request.getParameter("success"))) {
%>
    <p style="color:green;">Customer saved successfully!</p>
<%
    } else if ("1".equals(request.getParameter("error"))) {
%>
    <p style="color:red;">Error saving customer</p>
<%
    }
%>

<br>
<a href="dashboard.jsp">Back to Dashboard</a>

</body>
</html>
