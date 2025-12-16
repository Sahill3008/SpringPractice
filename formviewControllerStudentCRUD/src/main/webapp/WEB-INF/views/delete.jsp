<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<html>

<body>

	<h2>Confirm Delete</h2>

	<form action="/delete/${id}" method="post">
		<button type="submit">Yes Delete</button>
	</form>

	<br>
	<a href="/view">Cancel</a>

</body>

</html>