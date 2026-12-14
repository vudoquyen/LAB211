/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bo;

import entity.Student;
import entity.StudentCourse;
import entity.StudentCourse.ProgrammingLanguage;
import utils.Validator;

/**
 *
 * @author win
 */
public class StudentCourseInputer {

    private StudentCourse studentCourse;

    public StudentCourseInputer() {
        studentCourse = new StudentCourse();
    }

    public StudentCourse input(Student student) {
        studentCourse.setStudent(student);
        studentCourse.setSemester(Validator.getString("Enter Semester: ", "Invalid!", "[A-Za-z\\d]+"));
        studentCourse.setCourseName(ProgrammingLanguage.
                getLanguage(Validator.getInt("Only three courses:\n"
                        + "\t1-Java\n"
                        + "\t2-.Net\n"
                        + "\t3-C/C++\n"
                        + "Enter your choice:",
                        "Please enter number 1->3", "Invalid", 1, 3)));
        return studentCourse;
    }
}
