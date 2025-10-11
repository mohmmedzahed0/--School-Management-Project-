package Sch_Service;
import School_Management.Grade;
import School_Management.School;
import School_Management.Student;
import School_Management.Teacher;

//يعني إن كلاس SchoolServices يملك كائن من نوع School علشان يستخدمه داخل الخدمات اللي هيقدمها.
//ده اسمه composition (أو أحيانًا dependency).
public class SchoolServices {
School school;

    public SchoolServices(School school) {
        this.school = school;
    }

    public School getSchool() {
        return school;
    }

    public void addStudent (Student student){
    this.school.getStudent().add(student);
    }

    public void removeStudent (Student student){
        this.school.getStudent().remove(student);
    }

    public void addTeacher (Teacher teacher){
        this.school.getTeacher().add(teacher);
    }

    public void removeTeacher (Teacher teacher){
        this.school.getTeacher().remove(teacher);
    }

    public void addGrade (Grade grade){
        this.school.getGrades().add(grade);
    }
    public void removeGrade (Grade grade){
        this.school.getGrades().remove(grade);
    }

    public Student getStudentByName(String name){
        for (Student student: school.getStudent()){

            if (student.getName().equals(name)){

                return student;
            }
        }
//        if name not here
        return null;
    }
public  Teacher getTeacherByName(String name){
        for (Teacher teacher: school.getTeacher()){
            if (teacher.getName().equals(name)){
                return teacher;
            }

        }
return null;
    }

    public Grade getGradesByCode(String code) {
        for (Grade grade : school.getGrades()) {
            if (grade.getCode().equals(code)) {
                return grade;
            }

        }
        return null;
    }
}
