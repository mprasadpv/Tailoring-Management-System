<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Registration</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div style="display:flex; justify-content:center; align-items:center; height:100vh;">

    <form method="post" action="<%= request.getContextPath() %>/RegisterServlet">

        <h2 style="text-align:center;">Admin Registration</h2>

        <label>Full Name</label>
        <input type="text" name="admin_name" placeholder="Enter full name" required>

        <label>Email</label>
        <input type="email" name="email" placeholder="Enter email" required>

        <label>Password</label>
        <input type="password" name="password" placeholder="Enter password" required>

        <label>Confirm Password</label>
        <input type="password" name="confirm" placeholder="Re-enter password" required>

        <button type="submit">Register</button>

        <% if ("success".equals(request.getParameter("msg"))) { %>
            <p class="success">Registration successful. You can login now.</p>
        <% } else if ("error".equals(request.getParameter("msg"))) { %>
            <p class="error">Passwords do not match or email exists.</p>
        <% } %>

        <p style="text-align:center; margin-top:15px;">
            <a href="index.jsp">Back to Home</a>
        </p>

    </form>

</div>

</body>
</html>
