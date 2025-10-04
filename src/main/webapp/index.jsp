<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head><title>Text quest</title></head>
<body>
<h2>Welcome to a text quest!</h2>
<p>
You are an adventurer who finds yourself at the entrance to forgotten ruins.
They say a powerful artifact is hidden inside. But few
return alive...
</p>
<form action="game" method="post">
    <p>Enter your name:</p>
    <input type="text" name="playerName" required>
    <button type="submit">Start</button>
</form>
</body>
</html>
