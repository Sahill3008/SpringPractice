<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<html>

<body>

	<h2>Add Student</h2>

	<form action="save" method="post">
		ID: <input type="number" name="id"><br><br>
		Name: <input type="text" name="name"><br><br>
		Age: <input type="number" name="age"><br><br>
		<button type="submit">Save</button>
	</form>

</body>

</html>