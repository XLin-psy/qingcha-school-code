<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Edit User</title>
</head>
<body>
<h1>Edit User</h1>
<form action="/user/edit" method="post">
  <input type="hidden" name="id" value="${user.id}">
  <label for="username">Username:</label>
  <input type="text" id="username" name="username" value="${user.username}" required><br>
  <label for="password">Password:</label>
  <input type="password" id="password" name="password" value="${user.password}" required><br>
  <input type="submit" value="Update">
</form>
</body>
</html>