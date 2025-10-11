package ForExam.Revision;
// is a
// enum بيستخدم لما يكون عندك مجموعة قيم ثابتة ومعروفة ده بيقلل الأخطاء..
//enum Gender{male,female}
public class Employee {
    String name;
    int age;
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Employee() {
    }

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
    public static int sum(int a, int b) {
        return a + b;
    }
}





