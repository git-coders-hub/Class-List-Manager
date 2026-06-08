/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/SessionLocal.java to edit this template
 */
package az.ac.tut.ejb.bl;

import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author Lenovo
 */
@Local
public interface ClassListManagerLocal {
    void addStudent(Student student);

    Student findStudent(String studNum);

    void updateStudent(String surname, String studNum);

    void removeStudent(String studNum);

    List<Student> getStudents();
}
