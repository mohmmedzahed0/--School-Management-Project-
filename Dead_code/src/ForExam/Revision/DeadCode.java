package ForExam.Revision;
import java.util.Scanner;

public class DeadCode {
    public static void main(String[] args) {
//1- Differentiate between primitive data types and reference types in Java. Give examples.
// primitive  (byte, short, int, long, float, double, char, boolean)
// and will saved in stack
// reference (String,Integer, arrys,Object
// Referencer  Stack، Heap الكائن
// thar are all of motheds like in String uppercase lowercase length.
//      primitive
        int a=5;
        int b=5;
        System.out.println(a+b);

        //reference
        int[] arr1 = {1, 2, 3};
        int[] arr2 = arr1;
        arr1[0] = 9;
        System.out.println(arr2[0]); // 99
// if I want to save data in collections for example we will use wrapper class
//ArrayList<Integer> numbers = new ArrayList<Integer>();



// 2- What is the default value of instance variables in Java? What about local variables?
//String is null
// What about local variables اهنا ال بنعطيه القيمه ?
//instance variables being in the class.
//Local Variable be in mothed .

//3- Explain the difference between char and String. Why is String immutable?
//  String
//  reference هو عباره عن
//  (sequence of characters).
//(" ")
// and String objc
//Unicode لي توفير لي احرف باقي اللغات
//   char
//primitive
// (' ')
//Unicode لي توفير لي احرف باقي اللغات
// 2 بايت
//   بيخزن حرف واحد فقط

        /*
        4-What happens when you store an integer larger than Integer.MAX_VALUE? Demonstrate with code.
        int num=2147483647999;
        System.out.println(num);

       Error = java: integer number too large
         */
// 5,Write a program to ask the user for their full name and age, then print:
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your full name: ");
        String name = input.nextLine();
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        System.out.println("Welcome, " + name + "! You are " + age + " years old.");


// 6. Demonstrate how to use `System.out.printf()` to format output with:
//    - Left alignment
//    - Right alignment
//    - Two decimal places
        String name2 = "mode";
        double score = 95.5678;
        System.out.printf("Left aligned : %-15s |%n", name);
        System.out.printf("Right aligned: %15s |%n", name);
        System.out.printf("Score with 2 decimals: %.2f%n", score);
        input.close();

        /*
        7;What is and unboxing in Java? Provide examples.?
        1. autoboxing
        int count=10
        Integer num=count;
        that happened here java convert primitive to wrapper class
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);  // autoboxing

         Unboxing = العكس

        */


//?
// 8;How do you read a single character from the user in Java using Scanner? Why is this tricky?
//في Java مفيش طريقة مباشرة في Scanner لقراءة حرف واحد زي ما في لغات تانية
// tricky ليه الموضوع
// لأن Scanner مفيهوش دالة جاهزة لقراءة char



//  System.out.println("The bigger number is: "+ sum(10, 20) );
//        //    9.Write a Java program that takes two integers and prints:
//        public static int sum(int num1, int num2) {
//            if (num1 > num2) {
//                return num1;   // بيرجع الأكبر
//            } else {
//                return num2;
//            }
//        }

// 10 Explain why Scanner.close() should be used carefully in a program.
//    عشان البرنامج مايفضلش شغال علي طول مستني المستخمد يدخل بيانات تاني







//OOP

//       1.Define class members: attributes (fields), methods, and constructors. Give an example.
                Employee emp1 = new Employee("Ali", 25);
        emp1.displayInfo();
//    2.Explain the concept of constructor chaining using this() and super().
//    this بتشير الي mothed or constructor
//        super call Dad to extend;

//   3. What is the difference between static variables and instance variables? Provide code.
//    static call by name of class without use any Object
//    instance you mast make object to ues it for the class
        int result1 = Employee.sum(5, 10);

        //4 in Bank

//5.Can you overload the main() method in Java? If yes, demonstrate.
//Yes I can but jvm will choss basic mian and if U want to ues anothers you mast to call it.

// 6 in company

//7.Why is it a good practice to make fields private and provide getters and setters?
//to hide data and to make the access just form class, I don't allow to user to edit any think .
//by set and get

//8.What is the difference between interface inheritance and class inheritance
/*
interface inheritance
And you mast use key word implements
We will use it when need put Features
Interface = Contract (عقد): بيقول للكلاس "لازم تنفذ الحاجات دي".
Abstract methods
Default methods
static methods
Constructors you can't uos it caz we ues the constuctors to input default data we not need it in.


but in
class inheritance
And you mast use key word extends
Instance variables
Constructors
Relationship is-a
*/

       /*
9-Explain multiple inheritance of type in Java. How does it work with interfaces?
java dosn't access multiple
what the meaning
in java  the children can't inherit for more than one supre that's whe we ues multiple inheritance
the programmers calld Diamond Problem.
so to solve this problem uesing multiple inheritance.
  */

        /*10-Write a simple example showing aggregation between Library and Book classes.
 Book b1 = new Book("Java Basics", "John");
        Book b2 = new Book("OOP Concepts", "Mary");
        Library lib = new Library(" Library", "Cairo");
        Library.addBook(b1);
        Library.addBook(b2);

        lib.displayBooks();
*/
        /*
 11-Why can’t we instantiate an abstract class directly?
  caz  abstract class without body mast be have body to make object
     subclass (كلاس يرث منه ويكمل الدوال الناقصة) object وبعد كده تعمل
or inner class
   */

        /*12. Can an interface extend another interface? Show an example.
(yes)
Show an example.

package ForExam;
public interface Animal {
void num();
}
import ForExam.Animal;
public interface Dog extends Animal {
     void suond();
}
 */
        /*13.Write code to show dynamic method dispatch (using superclass reference and subclass object).

Dynamic Method Dispatch = اختيار الدالة المناسبة وقت التشغيل حسب نوع الكائن الحقيقي.
فائدته = بتخلي الكود مرن وقابل للتوسّع بدون ما تغير الكود الأصلي.
1.if you want to make objcit form interface  or abctrcit class
         *example in Bank

         */

        /*? 14. What are anonymous classes? Provide an example
         *
         *
         *
         * */

//  ?   15.   Explain the difference between checked exceptions and unchecked exceptions. Where do they appear in OOP design?
//Checked Exception example
//يعني بيكل بساطه اني عارف اني ممكن يكون في غلط هيحصل من المستخدم عشان كده بحاول احل المشكله اقبل متحصل
//Unchecked Exception
    }

}

