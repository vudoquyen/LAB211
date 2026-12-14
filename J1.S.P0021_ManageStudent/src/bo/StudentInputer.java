/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bo;

import entity.Student;
import utils.Validator;

/**
 *
 * @author win
 */
public class StudentInputer {

    private Student student;

    public StudentInputer() {
        student = new Student();
    }

    public Student inputID() {
        student.setId(Validator.getString("Enter id: ", "Invalid!", "[Ss]\\d+"));
        return student;
    }

    public Student inputName() {
        student.setStudentName(Validator.getString("Enter name student: ", "Invalid!", "[A-Za-z\\s]+"));
        return student;
    }
}
