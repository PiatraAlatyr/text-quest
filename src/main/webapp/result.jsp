<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" %>
<jsp:useBean id="state" scope="session" type="test.quest.model.GameState"/>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head><title>Result</title></head>
<body>
<c:choose>
    <c:when test="${state.won}">
        <p>Congratulations, ${state.playerName}! You've found the artifact and won!</p>
    </c:when>
    <c:otherwise>
        <p>Unfortunately, ${state.playerName}, you lost.</p>
    </c:otherwise>
</c:choose>
<p>Games played: ${state.gamesPlayed}</p>
<form action="game" method="post">
    <input type="hidden" name="action" value="restart">
    <button type="submit">Restart</button>
</form>
</body>
</html>
