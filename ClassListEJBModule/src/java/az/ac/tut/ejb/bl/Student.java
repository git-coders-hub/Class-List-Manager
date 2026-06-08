/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package az.ac.tut.ejb.bl;

import java.io.Serializable;

/**
 *
 * @author Lenovo
 */
public class Student {

private String name;
private String surname;
private String studNum;

    public Student() {
    }


    public Student(String name, String surname, String studNum) {
        this.name = name;
        this.surname = surname;
        this.studNum = studNum;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getStudNum() {
        return studNum;
    }

    public void setStudNum(String studNum) {
        this.studNum = studNum;
    }


    
}
