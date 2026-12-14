/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bo;

import entity.Student;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author win
 */
public class ManageStudent {

    private List<Student> list;

    public ManageStudent() {
        list = new ArrayList<>();
    }

    public List<Student> getList() {
        return list;
    }

    public void setList(List<Student> list) {
        this.list = list;
    }

    private boolean isExisted(String id) {
        for (Student students : list) {
            if (students.getId().equalsIgnoreCase(id)) {
                return true;
            }
        }
        return false;
    }

    public boolean add(Student student) throws Exception {
        if (isExisted(student.getId())) {
            throw new Exception("This ID is existed!");
        }
        return list.add(student);
    }

    public Student delete(String studentID) throws Exception {
        int index = getIndexRecord(studentID);
        if (index == -1) {
            throw new Exception("This record can not found!");
        }
        return list.remove(index);
    }

    private int getIndexRecord(String ID) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equalsIgnoreCase(ID)) {
                return i;
            }
        }
        return -1;
    }

    public void update(String oldStudentID, Student newStudent) throws Exception {
        int index = getIndexRecord(oldStudentID);
        if (index == -1) {
            throw new Exception("This record can not found!");
        }
        newStudent.setId(list.get(index).getId());
        list.get(index).setStudentName(newStudent.getStudentName());
    }

    public Student getStudentById(String id) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equalsIgnoreCase(id)) {
                return list.get(i);
            }
        }
        return null;
    }

    public ArrayList<Student> getListStudentByName(String name) {
        ArrayList<Student> result = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getStudentName().toLowerCase().contains(name.toLowerCase())) {
                result.add(list.get(i));
            }
        }
        return result;
    }
}
