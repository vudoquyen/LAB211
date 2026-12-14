package entity;

public class Student {

    private String id;
    private String studentName;

    public Student(String id, String studentName) {
        this.id = id;
        this.studentName = studentName;
    }

    public Student() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", studentName=" + studentName + '}';
    }
    
}
