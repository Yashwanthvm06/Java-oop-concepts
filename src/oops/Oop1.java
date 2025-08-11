package oops;
import java.util.*;

public class Oop1 {
    public static void main(String[] args) {
        //creation of an object which the instance of the class
        human h =new human();
        h.greet();
            student stu =new student();
        System.out.println(stu.name);
            student stu1 = new student();
            stu1.roll = 1;
            stu1.name = "Yashwanth";
            stu1.marks = 100.00f;
//            System.out.println(stu1.roll);
//            System.out.println(stu1.name);
//            System.out.println(stu1.marks);
        stu1.display();
        //instead of creating the above things we can create it in one line by  use  of constructor.


        //using constructor
        Scanner yay=new Scanner(System.in);
        int roll=yay.nextInt();
        String name=yay.next();
        float marks=yay.nextFloat();
        student stu2=new student(roll,name,marks);
        //it will  work if we give input
        stu2.display();


        //if we create like this a reference variable can also point like the normal variable
        student stu3=new student();
        student stu4=stu3;
        stu3.name = "Yashwanthhhhhuuuuu";
        System.out.println("this is stu4 : " + stu4.name);
    }
}
