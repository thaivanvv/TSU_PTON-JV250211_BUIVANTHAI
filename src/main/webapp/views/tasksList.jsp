<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 09/09/2025
  Time: 9:19 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Task List</title>
    <style>
        body{
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
            gap: 15px;
        }
        a[type = "button"]{
            width: 150px;
            height: 35px;
            line-height: 35px;
            text-align: center;
            color: white;
            background-color: darkgreen;
            border-radius: 5px;
        }
        button{
            width: 150px;
            height: 35px;
            background-color: darkgreen;
        }
    </style>
</head>
<body>
    <h1>Task List</h1>
    <a type="button" href="/tasks/add">Add New Task</a>
    <form class="search-container" method="get">
        <input type="text" value="searchName">
        <button type="submit">Search</button>
    </form>
    <table border="1">
        <thead>
        <tr>
            <th>ID</th>
            <th>TaskName</th>
            <th>AssigneeName</th>
            <th>DueDate</th>
            <th>Priority</th>
            <th>Attachment</th>
            <th>Desc</th>
            <th>Status</th>
            <th>Active</th>
        </tr>
        </thead>
        <tbody>
            <c:forEach var="t" items="${tasks}" varStatus="loop">
                <tr>
                    <td>${loop.index + 1}</td>
                    <td>${t.task_name}</td>
                    <td>${t.assignee_name}</td>
                    <td>${t.due_date}</td>
                    <td>${t.priority}</td>
                    <td><img src="${t.attachment_url}" alt="${t.task_name}" width="40px" height="40px"></td>
                    <td>${t.description}</td>
                    <td>${t.status}</td>
                    <td>
                        <a href="<%=request.getContextPath()%>/tasks/edit/${t.task_id}" style="color: blue">Edit</a>
                        <a href="<%=request.getContextPath()%>/tasks/delete/${t.task_id}" style="color: red;" onclick="confirm('Are you sure to delete this task?')">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <div id="page_container">
        <c:forEach var="p" items="${pages}">
            <a href="/tasks?size=5&page=${p}&searchName=${searchName}" style="${p != page ? "color: blue" : "color: black"}">${p}</a>
        </c:forEach>
    </div>

    <c:if test="${not empty message}">
        <script>
            alert(${message});
        </script>
    </c:if>
</body>
</html>
