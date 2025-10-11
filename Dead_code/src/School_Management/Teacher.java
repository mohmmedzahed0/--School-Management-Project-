package School_Management;
/*
يعني تعمل أكثر من طريقة لإنشاء كائن (object) من نفس الكلاس.
كل واحدة منهم بتشتغل حسب المدخلات (parameters) اللي انت هتديها.
وده اسمه Constructor Overloading.
*/
public class Teacher extends Person{
   private float salary;
    private String department;
    private String gradeName;

    public String getGradeName() {
        return gradeName;
    }

    public void setGradeName(String gradeName) {
        this.gradeName = gradeName;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Teacher(float salary, String department) {
        this.salary = salary;
        this.department = department;
    }

    public Teacher(String name, int age, String department,String gradeName) {
        super(name, age);
        this.department = department;
        this.gradeName=gradeName;
    }

    // عشان هاديه القيه بعدين لمه هعمل objc
    public Teacher() {
    }

}
