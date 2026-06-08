/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/StatefulEjbClass.java to edit this template
 */
package az.ac.tut.ejb.bl;

import java.util.ArrayList;
import java.util.List;
import javax.ejb.Stateful;


/**
 *
 * @author Lenovo
 */
@Stateful
public class ClassListManager implements ClassListManagerLocal {
    
private List<Student> list = new ArrayList();
    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")



    public ClassListManager() {
        
    }
    
    
@Override
    public void addStudent(Student stud){
        list.add(stud);
    }
    
@Override
    public Student findStudent(String studNum){
        Student stud = new Student();
        
        for(int x = 0; x < list.size(); x++){
            
            if(studNum.equalsIgnoreCase(list.get(x).getStudNum())){
            stud = list.get(x);
            return stud;
         }
        }
        return stud;
    }
    
@Override
    public void updateStudent(String surname, String studNum){
        Student stud = findStudent(studNum);
        
        stud.setSurname(surname);
        
    }
    
@Override
    public void removeStudent(String studNum){
        
        Student stud = findStudent(studNum);
        list.remove(stud);
    }
    
@Override
    public List<Student> getStudents(){
        return list;
    }
    
}
