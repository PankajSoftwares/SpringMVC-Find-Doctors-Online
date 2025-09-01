<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Doctor Details</title>
</head>
<body>
<h2>Doctor Details</h2>

<c:if test="${not empty doctor}">
    <p><strong>Name:</strong> ${doctor.doctorName}</p>
    <p><strong>Registration Number:</strong> ${doctor.doctorRegistrationNumber}</p>
    <p><strong>Qualification:</strong> ${doctor.qualification}</p>
    <p><strong>Gender:</strong> ${doctor.gender}</p>
</c:if>

<c:if test="${empty doctor}">
    <p>No doctor found with given details.</p>
</c:if>

<br>
<a href="doctorsearchform">Back to Search</a>
</body>
</html>
