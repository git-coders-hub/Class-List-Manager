<%-- 
    Document   : view_outcome
    Created on : 29 Dec 2025, 20:28:31
    Author     : Lenovo
--%>

<%@page import="az.ac.tut.ejb.bl.Student"%>
<%@page import="az.ac.tut.ejb.bl.ClassListManager"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>View Student Outcome Page</title>
    </head>
    <body>
        <h1>View Student Outcome</h1>
        
        <%
            Student cm = (Student)request.getAttribute("cm");
            String studNum = cm.getStudNum();
            String name = cm.getName();
            String surname = cm.getSurname();
        %>
        
        <table>
            <tr>
                <td>Student Number:</td>
                <td><%=studNum%></td>
            </tr>
            <tr>
                <td>Name:</td>
                <td><%=name%></td>
            </tr>
            <tr>
                <td>Surname</td>
                <td><%=surname%></td>
            </tr>
        </table>
            
            <ol>
            <li>Click <a href="index.html">here</a> to return to the welcome page.</li>
            <li>Click <a href="menu.html">here</a> to return to the main page.</li>
        </ol>
        
    </body>
</html>
