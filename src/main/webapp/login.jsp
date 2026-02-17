<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div style="display:flex; justify-content:center; align-items:center; height:100vh;">

    <form action="<%= request.getContextPath() %>/LoginServlet" method="post">

        <h2 style="text-align:center;">Admin Login</h2>

        <label>Email</label>
        <input type="text" name="email" placeholder="Enter email" required>

        <label>Password</label>
        <input type="password" name="password" placeholder="Enter password" required>

        <button type="submit">Login</button>

        <% if ("invalid".equals(request.getParameter("error"))) { %>
            <p class="error">Invalid email or password</p>
        <% } %>

        <p style="text-align:center; margin-top:15px;">
            <a href="index.jsp">Back to Home</a>
        </p>

    </form>

</div>

</body>
</html>
