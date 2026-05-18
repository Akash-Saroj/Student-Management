<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@page import="com.tys.dto.CourseDTO"%>
<%@page import="com.tys.dto.StudentDTO"%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@page import="java.util.List"%>
<%@page import="com.tys.entity.Course"%>
<%@page import="com.tys.entity.Student"%>

<html>
<head>
    <title>Edit Student</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #74ebd5, #9face6);
            margin: 0;
        }

        .container {
            width: 420px;
            margin: 60px auto;
            background: #fff;
            padding: 25px 30px;
            border-radius: 12px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.2);
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #333;
        }

        label {
            font-weight: bold;
            display: block;
            margin-top: 10px;
        }

        input, select {
            width: 100%;
            padding: 10px;
            margin-top: 6px;
            border-radius: 6px;
            border: 1px solid #ccc;
            font-size: 14px;
        }

        select {
            height: 120px;
        }

        button {
            width: 100%;
            margin-top: 20px;
            padding: 10px;
            background: linear-gradient(to right, #6a11cb, #2575fc);
            border: none;
            color: white;
            font-size: 16px;
            border-radius: 6px;
            cursor: pointer;
        }

        button:hover {
            opacity: 0.9;
        }

        .hint {
            font-size: 12px;
            color: #777;
        }
    </style>

</head>

<body>

<div class="container">

    <h2>Edit Student</h2>

    <form action="${pageContext.request.contextPath}/edit-student" method="post">

        <!-- Hidden ID -->
        <input type="hidden" name="id" value="${student.id}" />

        <!-- Name -->
        <label>Name:</label>
        <input type="text" name="name" value="${student.name}" required />

        <!-- Email -->
        <label>Email:</label>
        <input type="email" name="email" value="${student.email}" required />

        <label>Select Courses:</label>
        <select name="courseIds" multiple style="width:100%; height:150px;">
	
	<%
		List<Course> allCourses = (List<Course>) request.getAttribute("allCourses");
		List<Integer> selectedCourses = (List<Integer>) request.getAttribute("selectedCourses");

		for(Course c : allCourses)
		{
			boolean isSelected = selectedCourses.contains(c.getId());
	%>

	<option value="<%= c.getId() %>"
		<%= isSelected ? "selected" : "" %>>
		<%= c.getName() %>
	</option>

	<%
		}
	%>

</select>

        <div class="hint">Hold CTRL (Windows) or CMD (Mac) to select multiple</div>

        <button type="submit">Update Student</button>

    </form>

</div>

</body>
</html>

</body>
</html>