/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import bo.ManageStudent;
import bo.ManageStudentCourse;
import bo.StudentCourseInputer;
import bo.StudentInputer;
import entity.Student;
import entity.StudentCourse;
import java.util.ArrayList;
import utils.Validator;

/**
 *
 * @author win
 */
public class Controller {

    private ManageStudent studentManager;
    private ManageStudentCourse courseManager;
    private StudentInputer studentInputer;
    private StudentCourseInputer courseInputer;

    public Controller() {
        studentManager = new ManageStudent();
        courseManager = new ManageStudentCourse();
    }

    public StudentCourse addStudentCourse() throws Exception {
        studentInputer = new StudentInputer();
        courseInputer = new StudentCourseInputer();
        Student student = studentInputer.inputID();
        StudentCourse courseStudent;
        if (studentManager.getStudentById(student.getId()) == null) {
            student = studentInputer.inputName();
            studentManager.add(student);
        }
        courseStudent = courseInputer.input(studentManager.getStudentById(student.getId()));
        if (courseManager.add(courseStudent)) {
            return courseStudent;
        }
        throw new Exception("Can not add!");
    }

    public void findAndSort() throws Exception {
        String name = Validator.getString("Enter name student: ", "Invalid!", "[A-Za-z\\s]+");
        ArrayList<Student> listStudent = studentManager.getListStudentByName(name);
        ArrayList<StudentCourse> listCourse = courseManager.getListCourse(listStudent);
        if (listCourse.isEmpty()) {
            throw new Exception("Can not found!!!");
        }
        ManageStudentCourse result = new ManageStudentCourse();
        result.setList(listCourse);
        result.sortStudentsByName();
        System.out.println(result.toString());
    }

    public Student updateOrDelete(String type) throws Exception {
        studentInputer = new StudentInputer();
        String id = Validator.getString("Enter id you want U or D: ", "Invalid!", "[Ss]\\d+");
        Student student = studentManager.getStudentById(id);
        if (student == null) {
            throw new Exception("Can not found!!!");
        }
        if (type.equalsIgnoreCase("U")) {
            Student newStudent = studentInputer.inputName();
            studentManager.update(student.getId(), newStudent);
            return newStudent;
        } else if (type.equalsIgnoreCase("D")) {
            courseManager.delete(student);
            return studentManager.delete(id);
        }
        throw new Exception("Just U or D");
    }

    public void report() throws Exception {
        String result = courseManager.report();
        if (result == null) {
            throw new Exception("List is empty!!!");
        }
        System.out.println(result);
    }

}
