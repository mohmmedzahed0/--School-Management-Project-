package main;
import Sch_Service.SchoolServices;
import School_Management.Grade;
import School_Management.School;
import School_Management.Student;
import School_Management.Teacher;
import java.util.Scanner;
/*2. استخدام Setter / Getter
🔹 نستخدمهم لما:
مش كل القيم معروفة وقت إنشاء الكائن،
أو لما نحتاج نغيّر البيانات بعد الإنشاء.*/
public class HMI {

    public static void start() {
        Scanner input = new Scanner(System.in);
        School school = HMI.createSchool();
        SchoolServices schoolServices = new SchoolServices(school);
        String action;

        System.out.println("Welcome to " + school.getNameSchool() + " in " + school.getAddress());

        do {
            System.out.println("  Shaarawy School "  );
            System.out.println("-----------------------");

            System.out.println("addStudent");
            System.out.println("printAllStudent");
            System.out.println("addTeacher");
            System.out.println("printAllTeacher");
            System.out.println("searchTeacher");
            System.out.println("searchStudent");
            System.out.println("addGrade");
            System.out.println("exit");
            System.out.println("----------------------");
            System.out.println("what you want to do? ");
            action = input.next();
            if (action.equalsIgnoreCase("addStudent")) {
                Student student = new Student();
                System.out.print("Enter the name: ");
                student.setName(input.next());
                System.out.print("Enter the age: ");
                student.setAge(input.nextInt());
                System.out.print("Enter the phone number: ");
                student.setParentPhNumber(input.nextInt());
                System.out.print("Enter ID: ");
                student.setName(input.next());
                schoolServices.addStudent(student);

            } else if (action.equalsIgnoreCase("printAllStudent")) {
                for (Student student : school.getStudent()) {
                    System.out.println("Name: " + student.getName() + " Age: " + student.getAge()+ "phone number" +student.getParentPhNumber());
                }

            } else if (action.equalsIgnoreCase("addTeacher")) {
                Teacher teacher = new Teacher();
                System.out.print("Enter the name: ");
                teacher.setName(input.next());
                System.out.print("Enter the age: ");
                teacher.setAge(input.nextInt());
                System.out.print("Enter the department: ");
                teacher.setDepartment(input.next());
                System.out.print("Enter the salary: ");
                teacher.setSalary(input.nextFloat());
                schoolServices.addTeacher(teacher);

            } else if (action.equalsIgnoreCase("printAllTeacher")) {
                for (Teacher teacher : school.getTeacher()) {
                    System.out.println("Name: " + teacher.getName() +
                            ", Age: " + teacher.getAge() +
                            ", Department: " + teacher.getDepartment() +
                            ", Salary: " + teacher.getSalary());
                }

            } else if (action.equalsIgnoreCase("searchTeacher")) {
                HMI.searchTeacher(school);

            } else if (action.equalsIgnoreCase("searchStudent")) {
                HMI.searchStudent(school);

            }else if (action.equalsIgnoreCase("addGrade")){
              HMI.addGrade();
            } else if (action.equalsIgnoreCase("exit")) {
                System.out.println("Exiting program...");
                break;

            } else {
                System.out.println("Invalid option, please try again.");
            }

        } while (true);
/* البرنامج هيفضل شغل طلما
* else if (action.equalsIgnoreCase("exit")) {
                System.out.println("Exiting program...");
                break;
* break to stoping
*
* */
    }

    private static School createSchool() {
        School school = new School();
        school.setAddress("Cairo");
        school.setPhoneNum(262699556);
        school.setNameSchool("El Shaarawy School");
        return school;
    }

    public static void searchTeacher(School school) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter teacher name to search: ");
        String searchName = input.next();

        for (Teacher teacher : school.getTeacher()) {
            if (teacher.getName().equalsIgnoreCase(searchName)) {
                System.out.println("Teacher found: " + teacher.getName());
                return;
            }
        }
        System.out.println("Teacher not found.");
    }


    public static void addGrade() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the name of class: ");
        String gradeName = input.next();

        System.out.print("Enter grade code: ");
        String gradeCode = input.next();

        Grade grade = new Grade(gradeName, gradeCode);


        System.out.print("Enter teacher name: ");
        String nameTeacher = input.next();
        System.out.print("Enter age teacher: ");
        int ageTeacher = input.nextInt();

        System.out.print("Enter department: ");
        String department = input.next();

        Teacher teacher = new Teacher(nameTeacher, ageTeacher, department, gradeName);
        teacher.setGradeName(gradeName);
        grade.setTeacher(teacher);

        System.out.print("How many students in this grade? ");
        int count = input.nextInt();
        for (int i = 0; i < count; i++) {
            Student student = new Student();
            System.out.print("Enter student name: ");
            System.out.print("How many marks? ");

            double[] marks = new double[count];
            String[] subjects = {"Arabic", "English", "Science", "Math", "Computer", "Religion"};
            double total =0;
            for (String subject : subjects) {
                System.out.print("Enter marks for " + subject + ": ");
                double mark = input.nextDouble();
                total = total + mark;
            }
            double average = total / subjects.length;
            System.out.println("Average marks: " + average);
            student.setMarks(marks);
            student.setName(input.next());

            System.out.print("Enter age: ");
            student.setAge(input.nextInt());

            System.out.print("Enter ID: ");
            student.setId(input.next());

            student.setGradeName(gradeName);
            grade.addstudent(student);
        }


}
    public static void searchStudent(School school) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter student name to search: ");
        String searchName = input.next();
        for (Student student : school.getStudent()) {
            if (student.getName().equalsIgnoreCase(searchName)) {
                System.out.println("Student found: " +"Name is"+ student.getName()+"Age is "+student.getAge()+"the number is"+student.getParentPhNumber());
                return;
            }
        }
        System.out.println("Student not found.");
    }
}
