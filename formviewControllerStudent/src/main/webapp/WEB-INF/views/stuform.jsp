<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

	<!DOCTYPE html>
	<html>

	<head>
		<title>Student Form</title>
	</head>

	<body>

		<h2>Enter Student Details</h2>

		<form action="store" method="post">

			<label>ID:</label>
			<input type="number" name="i" required />
			<br /><br />

			<label>Name:</label>
			<input type="text" name="n" required />
			<br /><br />

			<label>Age:</label>
			<input type="number" name="a" required />
			<br /><br />
			<label>Gender:</label>
			<input type="text" name="g" required />
			<br /><br />



			<button type="submit">Submit</button>

		</form>

	</body>

	</html>