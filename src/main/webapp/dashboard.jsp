<%@ page language="java" %>
<%
    // Session protection
    if (session.getAttribute("adminEmail") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>

    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background-color: #f4f6f8;
        }

        /* TOP BAR */
        .topbar {
            background-color: #2c2f33;
            color: white;
            padding: 20px;
            text-align: center;
            font-size: 24px;
            font-weight: bold;
        }

        /* MAIN LAYOUT */
        .container {
            display: flex;
            height: calc(100vh - 80px);
        }

        /* LEFT MENU */
        .sidebar {
            width: 250px;
            background-color: #2c2f33;
            padding: 20px;
        }

        .sidebar a {
            display: block;
            background-color: #4682B4;
            color: white;
            text-decoration: none;
            padding: 12px;
            margin-bottom: 15px;
            text-align: center;
            font-weight: bold;
            border-radius: 5px;
        }

        .sidebar a:hover {
            background-color: #5a9bd4;
        }

        /* CONTENT AREA */
        .content {
            flex: 1;
            padding: 40px;
        }

        .welcome {
            font-size: 20px;
            margin-bottom: 20px;
        }

        .card {
            background-color: white;
            padding: 25px;
            border-radius: 8px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.15);
            width: 60%;
        }
    </style>
</head>

<body>

<!-- TOP BAR -->
<div class="topbar">
    WELCOME TO ADMIN DASHBOARD
</div>

<!-- MAIN AREA -->
<div class="container">

    <!-- LEFT MENU (Same as Swing buttons) -->
    <div class="sidebar">
        <a href="customer.jsp">Customer Entry Form</a>
        <a href="measurement.jsp">Measurement Form</a>
        <a href="order.jsp">Order Management</a>
        <a href="CustomerTableServlet">Show Customer Table</a>
        <a href="LogoutServlet">Logout</a>
    </div>

    <!-- CENTER CONTENT -->
    <div class="content">
        <div class="card">
            <div class="welcome">
                Welcome Admin
            </div>

            <p>
                Use the menu on the left to manage:
            </p>

            <ul>
                <li>Customer details</li>
                <li>Measurements</li>
                <li>Orders & payments</li>
                <li>Customer order summary</li>
            </ul>

            <p>
                Logged in as:
                <b><%= session.getAttribute("adminEmail") %></b>
            </p>
        </div>
    </div>

</div>

</body>
</html>
