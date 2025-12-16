<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

	<!DOCTYPE html>
	<html>

	<head>
		<title>Tester Details</title>
	</head>

	<body>

		<h2>Tester Details</h2>

		<table border="1" cellpadding="10">
			<tr>
				<th>ID</th>
				<td>${t.id}</td>
			</tr>
			<tr>
				<th>Name</th>
				<td>${t.name}</td>
			</tr>
			<tr>
				<th>Age</th>
				<td>${t.age}</td>
			</tr>
			<tr>
				<th>Salary</th>
				<td>${t.salary}</td>
			</tr>
		</table>

		<br><br>
		<a href="fetch">Go Back</a>

	</body>

	</html>