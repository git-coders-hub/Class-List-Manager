<%-- 
    Document   : view_list_outcome
    Created on : 29 Dec 2025, 20:33:05
    Author     : Lenovo
--%>

<%@page import="az.ac.tut.ejb.bl.Student"%>
<%@page import="java.util.List"%>
<%@page import="az.ac.tut.ejb.bl.ClassListManager"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>View List Outcome Page</title>
    </head>
    <body>
        <h1>View List Outcome</h1>
        
        <%
            List<Student> list = (List<Student>)request.getAttribute("list");
            
            for(int x = 0; x < list.size(); x++){
                Student cm = list.get(x);
                
                String studNum = cm.getStudNum();
                String name = cm.getName();
                String surname = cm.getSurname();
            
        %>
        
        <table>
            <tr>
                <td>Student Number</td>
                <td>Name </td>
                <td>Surname </td>
            </tr>
            <tr>
                <td><%=studNum%></td>
                <td><%=name%></td>
                <td><%=surname%></td>
            </tr>
        </table>
            <%}%>
            
            
            <ol>
            <li>Click <a href="index.html">here</a> to return to the welcome page.</li>
            <li>Click <a href="menu.html">here</a> to return to the main page.</li>
        </ol>
    </body>
</html>
