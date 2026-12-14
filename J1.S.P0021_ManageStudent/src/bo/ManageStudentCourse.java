/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bo;

import entity.Student;
import entity.StudentCourse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author win
 */
public class ManageStudentCourse {

    private List<StudentCourse> list;

    public ManageStudentCourse() {
        list = new ArrayList<>();
    }

    public List<StudentCourse> getList() {
        return list;
    }

    public void setList(List<StudentCourse> list) {
        this.list = list;
    }

    private boolean isExisted(StudentCourse studentCourse) {
        for (StudentCourse course : list) {
            if (course.getStudent().getId().equalsIgnoreCase(studentCourse.getStudent().getId())
                    && course.getStudent().getStudentName().equalsIgnoreCase(studentCourse.getStudent().getStudentName())
                    && course.getSemester().equalsIgnoreCase(studentCourse.getSemester())
                    && course.getCourseName().valueLanguage().equals(course.getCourseName().valueLanguage())) {
                return true;
            }
        }
        return false;
    }

    public boolean add(StudentCourse studentCourse) throws Exception {
        if (isExisted(studentCourse)) {
            throw new Exception("This record is Existed!");
        }
        return list.add(studentCourse);
    }
    
    private boolean isExistedStudent(Student student){
        for (StudentCourse studentCourse : list) {
            if(studentCourse.getStudent().equals(student)){
                return true;
            }
        }
        return false;
    }
    public boolean delete(Student student) throws Exception {
        if (!isExistedStudent(student)) {
            throw new Exception("Can not found student record !");
        }
        for (int i = list.size() - 1; i >= 0; i--) {
            if(list.get(i).getStudent().equals(student)){
                list.remove(i);
            }
        }
        return true;
    }

    public ArrayList<StudentCourse> getListCourse(ArrayList<Student> students) {
        ArrayList<StudentCourse> result = new ArrayList<>();
        for (StudentCourse studentCourse : list) {
            for (Student student : students) {
                if (studentCourse.getStudent().getId().equals(student.getId())
                        && studentCourse.getStudent().getStudentName().equals(student.getStudentName())) {
                    result.add(studentCourse);
                }
            }
        }
        return result;
    }

    public void sortStudentsByName() {
        Collections.sort(list);
    }

    @Override
    public String toString() {
        if (list.isEmpty()) {
            return null;
        }
        String str = String.format("|%5s|%15s|%10s|%15s|\n", "No.", "Student Name",
                "Semester", "Course Name");
        for (int i = 0; i < list.size(); i++) {
            str += String.format("|%5s|%15s|%10s|%15s|\n", i + 1,
                    list.get(i).getStudent().getStudentName(),
                    list.get(i).getSemester(),
                    list.get(i).getCourseName().valueLanguage());
        }
        return str;
    }

    private HashMap<String, Integer> generateReport() {
        HashMap<String, Integer> reports = new HashMap<>();
        for (StudentCourse studentCourse : list) {
            String key = studentCourse.getStudent().getId() + "#"
                    + studentCourse.getStudent().getStudentName() + "#"
                    + studentCourse.getCourseName().valueLanguage();
            reports.put(key, reports.getOrDefault(key, 0) + 1);
        }
        return reports;
    }

    public String report() {
        if (list.isEmpty()) {
            return null;
        }
        HashMap<String, Integer> reports = generateReport();
        String str = String.format("|%5s|%15s|%10s|%15s|\n", "No.", "Student Name", "Course", "Total of Course");
        int count = 1;
        for (String key : reports.keySet()) {
            String[] parts = key.split("#");
            String studentName = parts[1];
            String course = parts[2];
            int total = reports.get(key);
            str += String.format("|%5s|%15s|%10s|%15s|\n", count++, studentName, course, total);
        }
        return str;
    }
}
