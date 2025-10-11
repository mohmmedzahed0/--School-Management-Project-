package School_Management;

import java.util.ArrayList;

public class Grade {
String code;
String nameGrade;
Teacher teacher;
ArrayList<Student> student;
    public Grade(String nameGrade, String code) {
        this.nameGrade = nameGrade;
        this.code = code;
        this.student = new ArrayList<>();

    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNameGrade() {
        return nameGrade;
    }

    public void setNameGrade(String nameGrade) {
        this.nameGrade = nameGrade;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public ArrayList<Student> getStudent() {
        return student;
    }
public void addstudent(Student student){
        this.student.add(student);
}

public void removestudent(Student student){
    this.student.remove(student);
}

}
