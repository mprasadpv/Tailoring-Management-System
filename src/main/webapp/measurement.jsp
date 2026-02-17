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
    <title>Measurement Entry</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h2>Measurement Entry Form</h2>

<form method="post" action="<%= request.getContextPath() %>/MeasurementServlet">

   Customer ID:
<input type="number" name="customer_id" required><br><br>


    Chest:
    <input type="number" step="0.01" name="chest" required><br><br>

    Waist:
    <input type="number" step="0.01" name="waist" required><br><br>

    Hip:
    <input type="number" step="0.01" name="hip" required><br><br>

    Shoulder:
    <input type="number" step="0.01" name="shoulder" required><br><br>

    Sleeve:
    <input type="number" step="0.01" name="sleeve_length" required><br><br>

    <button type="submit">Save Measurement</button>
</form>

<%
    if ("1".equals(request.getParameter("success"))) {
%>
    <p style="color:green;">Measurement saved successfully!</p>
<%
    } else if ("1".equals(request.getParameter("error"))) {
%>
    <p style="color:red;">Error saving measurement</p>
<%
    }
%>

<br>
<a href="dashboard.jsp">Back to Dashboard</a>

</body>
</html>
