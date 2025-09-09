<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 09/09/2025
  Time: 9:33 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Task</title>
    <style>
        body{
            display: flex;
            justify-content: center;
            align-items: center;
        }
        form{
            border: 1px solid black;
            display: flex;
            flex-direction: column;
            gap: 5px;
        }
        .priority_boc{
            display: flex;
            flex-direction: column;
        }
        .status_container{
            display: flex;
            flex-direction: row;
            gap: 5px;
        }
    </style>
</head>
<body>
    <form:form modelAttribute="task" action="/tasks/add" method="post" enctype="multipart/form-data">
        <form:label path="task_name">Task Name: </form:label>
        <form:input path="task_name"/>
        <form:errors path="task_name" cssClass="errors"/>

        <form:label path="assignee_name">Assginee Name: </form:label>
        <form:input path="assignee_name"/>
        <form:errors path="assignee_name" cssClass="errors"/>

        <form:label path="due_date">Due Date: </form:label>
        <form:input path="due_date" type="date"/>
        <form:errors path="due_date" cssClass="errors"/>

        <form:label path="priority">Priority: </form:label>
        <div class="priority_boc">
            <form:select path="priority">
                <form:option value="High" label="High"/>
                <form:option value="Medium" label="Medium"/>
                <form:option value="Low" label="Low"/>
            </form:select>
        </div>
        <form:errors path="priority" cssClass="errors"/>

        <form:label path="attachment_url">Attachment: </form:label>
        <input type="file" name="attachment_url">

        <form:label path="description">Description: </form:label>
        <form:input path="description"/>
        <form:errors path="description" cssClass="errors"/>

        <form:label path="Status">Status: </form:label>
        <div class="status_container">
            <form:radiobutton path="status" value="0" label="Done"/>
            <form:radiobutton path="status" value="1" label="Progress"/>
            <form:radiobutton path="status" value="2" label="canceled"/>
        </div>

        <input type="submit" value="Submit">
    </form:form>
</body>
</html>
