package constructor_chaining;

public class Person {
    String name;
    int age;
     Person(String na, int a){
        this.name=na;
        this.age=a;
        System.out.println("Person constructor :  " + "Name: "+name+" "+"Age: "+age);
    }
}
