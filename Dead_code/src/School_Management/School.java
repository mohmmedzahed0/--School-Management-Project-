package School_Management;
import java.util.ArrayList;

public class School {
String nameSchool;
String address;
int phoneNum;

ArrayList<Student> Student;
ArrayList<Teacher> Teacher;
ArrayList<Grade> Grades;

    public <Grades> School() {
    /*
    بتنشئ قوائم فاضية في الذاكرة (Heap) لكل نوع من البيانات.
وبتربطها بالكائن الجديد من School.
    عشان احجز مساحه في الذاكره لمه اجي اعمل objc
     */
  this.objc();
    }

    public School(String nameSchool) {
        this.nameSchool = nameSchool;
        this.objc();
    }
    private void objc(){
  /*بتحجز مساحة في الهيب (Heap).
بتنشيء فعليًا كائن ArrayList فاضي.
تجهّز الصناديق (القوائم) الفاضية علشان المدرسة تبقى جاهزة تستقبل بيانات (مدرسين، طلبة، فصول).
وبتخلي المتغيّر teachers يشاور على الكائن ده في الذاكرة.
*/
        this.Teacher=new ArrayList<Teacher>() ;
        this.Student=new ArrayList<Student>() ;
        this.Grades=new ArrayList<Grade>();

    }

    public String getNameSchool() {
        return nameSchool;
    }

    public void setNameSchool(String nameSchool) {
        this.nameSchool = nameSchool;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(int phoneNum) {
        this.phoneNum = phoneNum;
    }

    public ArrayList<Student> getStudent() {
        return Student;
    }

    public  ArrayList<Teacher> getTeacher() {
        return Teacher;
    }

    public ArrayList<Grade> getGrades() {
        return Grades;
    }

}
