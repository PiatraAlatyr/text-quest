<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head><title>Quest</title></head>
<body>
<p>${question}</p>
<form action="game" method="post">
    <input type="text" name="answer" placeholder="Your choose (1/2)" required>
    <button type="submit">Answer</button>
</form>
</body>
</html>
