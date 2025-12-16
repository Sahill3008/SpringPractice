<%@ taglib uri="jakarta.tags.core" prefix="c" %>

	<html>

	<body>

		<h2>Student List</h2>

		<a href="add">Add Student</a><br><br>

		<table border="1">
			<tr>
				<th><a href="/?sortBy=id">ID</a></th>
				<th><a href="/?sortBy=name">Name</a></th>
				<th><a href="/?sortBy=age">Age</a></th>
				<th>Update</th>
				<th>Delete</th>
			</tr>

			<c:forEach var="s" items="${students}">
				<tr>
					<td>${s.id}</td>
					<td>${s.name}</td>
					<td>${s.age}</td>
					<td><a href="edit?id=${s.id}">Update</a></td>
					<td><a href="delete?id=${s.id}">Delete</a></td>
				</tr>
			</c:forEach>

		</table>

		<br>

		<c:forEach begin="0" end="${totalPages-1}" var="i">
			<a href="/?page=${i}&sortBy=${sortBy}">${i+1}</a>
		</c:forEach>

	</body>

	</html>