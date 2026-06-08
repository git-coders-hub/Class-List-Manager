/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package za.ac.tut.web;

import az.ac.tut.ejb.bl.ClassListManager;
import az.ac.tut.ejb.bl.ClassListManagerLocal;
import az.ac.tut.ejb.bl.Student;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Lenovo
 */
public class ControlServlet extends HttpServlet {
@EJB
ClassListManagerLocal cml;
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String msg = "", name = "", surname = "", studNum = "";
        String op = (String)request.getParameter("op");
        
        if(op.equalsIgnoreCase("add")){
            studNum = (String)request.getParameter("studNum");
            name = (String)request.getParameter("name");
            surname = (String)request.getParameter("surname");
            
            Student cm = new Student(name, surname, studNum);
            cml.addStudent(cm);
            
            msg = "add_student_outcome.jsp";
            
        } else if(op.equalsIgnoreCase("remove")){
            
            studNum = (String)request.getParameter("studNum");
            
            
            cml.removeStudent(studNum);
            
            msg = "remove_student.jsp";
        } else if(op.equalsIgnoreCase("modify")){
            
            studNum = (String)request.getParameter("studNum");
            surname = (String)request.getParameter("surname");
            
            
            cml.updateStudent(surname, studNum);
            
            
            msg = "modify_student_outcome.jsp";
            
        } else if(op.equalsIgnoreCase("view")){
            
            studNum = (String)request.getParameter("studNum");
            Student cm = cml.findStudent(studNum);
            
            request.setAttribute("cm", cm);
            msg="view_outcome.jsp";
            
            if(cm == null){
                msg = "no_student_found.jsp";
            }
            
        } else {
            
            List<Student> list = cml.getStudents();
            request.setAttribute("list", list);
            
            msg = "view_list_outcome.jsp";
        }
        
        RequestDispatcher dp = request.getRequestDispatcher(msg);
        dp.forward(request, response);
        
    }

}
