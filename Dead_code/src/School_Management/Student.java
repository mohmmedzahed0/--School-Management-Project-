package School_Management;
import java.util.ArrayList;

public class Student extends Person{
   private int ParentPhNumber;
   private String id;
   private String gradeName;
    private double[] marks; ;

    public double[] getMarks() {
        return marks;
    }

    public void setMarks(double[] marks) {
        this.marks = marks;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGradeName() {
        return gradeName;
    }

    public void setGradeName(String gradeName) {
        this.gradeName = gradeName;
    }

    public int getParentPhNumber() {
        return ParentPhNumber;
    }

    public void setParentPhNumber(int parentPhNumber) {
        ParentPhNumber = parentPhNumber;
    }

    public Student(String name, int age, int parentPhNumber,int id,String gradeName,double[] marks) {
        super(name, age);
        this.ParentPhNumber = parentPhNumber;
         this.gradeName=gradeName;
        this.marks = marks;
    }


//    public int  calculateAverage(){
//
//
//    }


    // عشان هاديه القيه بعدين لمه هعمل objc
    public Student() {
    }

}
