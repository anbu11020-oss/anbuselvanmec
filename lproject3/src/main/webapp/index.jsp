<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student App</title>
</head>
<body>
    <h2>Student App</h2>
    <button type="button" id="btnview">view</button>
    <button type="button" id="btnadd">Add</button>
   
</body> 
    <script>
        document.getElementById("btnview").addEventListener('click',
            function(){
                window.location.href='<%=request.getContextPath()%>/Students';
            });
            document.getElementById('btnadd').addEventListener('click',
                function(){
                    window.location.href = '<%= request.getContextPath() %>/addStudent.jsp'
                }
            )
    </script>
</html>