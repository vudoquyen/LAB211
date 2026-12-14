/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entity;

/**
 *
 * @author win
 */
public class StudentCourse implements Comparable<StudentCourse> {

    public enum ProgrammingLanguage {
        JAVA("JAVA"),
        DOT_NET(".NET"),
        C_CPP("C/C++");
        private String language;

        // Constructor
        ProgrammingLanguage(String language) {
            this.language = language;
        }

        public static ProgrammingLanguage getLanguage(int type) {
            switch (type) {
                case 1:
                    return JAVA;
                case 2:
                    return DOT_NET;
                case 3:
                    return C_CPP;
                default:
                    throw new AssertionError();

            }
        }

        public String valueLanguage() {
            return language;
        }
    }
    private Student student;
    private String semester;
    private ProgrammingLanguage courseName;

    public StudentCourse(Student student, String semester, ProgrammingLanguage courseName) {
        this.student = student;
        this.semester = semester;
        this.courseName = courseName;
    }

    public StudentCourse() {
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public ProgrammingLanguage getCourseName() {
        return courseName;
    }

    public void setCourseName(ProgrammingLanguage courseName) {
        this.courseName = courseName;
    }

    @Override
    public int compareTo(StudentCourse o) {
        return courseName.compareTo(o.courseName);
    }

    @Override
    public String toString() {
        return "StudentCourse{" + student.getId() + ","
                + student.getStudentName() + ","
                + semester + ","
                + courseName.valueLanguage() + '}';
    }

}
