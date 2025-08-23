<% @ page 
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Student</title>
</head>
<body>
    <h2>Add Student</h2>
    <%
    string msg = (string) session.getAttribute("msg")
    if(msg!=null){ }
    %>
    <p style="colour: red;"><%=msg %></p>
    <%
    session.removeAttribute("msg");
}
%>

<form action="<%= request.getContextpath() %>/student/add"method="post";
    <form action="">
        <label >Name: <input type="text" name="name" required</label><br><br>
        <label >Age: <input type="number" name="age" min="0" required></label><br><br>
        </form>
        <a href="<%= request.getContextPath() %>/">Home</a>
</body>
</html>