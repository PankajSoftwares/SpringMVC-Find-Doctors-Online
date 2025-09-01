<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Search Doctor</title>
</head>
<body>
<h2>Search Doctor</h2>

<form action="searchByName" method="post">
    <label>Search by Name:</label>
    <input type="text" name="doctorName" required>
    <button type="submit">Search</button>
</form>

<br>

<form action="searchByRegNo" method="post">
    <label>Search by Registration Number:</label>
    <input type="text" name="regNo" required>
    <button type="submit">Search</button>
</form>

</body>
</html>
