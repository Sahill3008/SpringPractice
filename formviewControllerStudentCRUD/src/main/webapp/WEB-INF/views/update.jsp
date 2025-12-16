<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<html>

<body>

	<h2>Update Student</h2>

	<form action="update" method="post">
		<input type="hidden" name="id" value="${student.id}">
		Name: <input type="text" name="name" value="${student.name}"><br><br>
		Age: <input type="number" name="age" value="${student.age}"><br><br>
		<button type="submit">Update</button>
	</form>

</body>

</html>