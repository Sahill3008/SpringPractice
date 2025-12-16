<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Tester Form</title>
</head>
<body>

    <h2>Enter Tester Details</h2>

    <form action="send" method="post">

        <label>ID:</label>
        <input type="number" name="id" required />
        <br/><br/>

        <label>Name:</label>
        <input type="text" name="name" required />
        <br/><br/>

        <label>Age:</label>
        <input type="number" name="age" required />
        <br/><br/>

        <label>Salary:</label>
        <input type="number" step="0.01" name="salary" required />
        <br/><br/>

        <button type="submit">Submit</button>

    </form>

</body>
</html>
