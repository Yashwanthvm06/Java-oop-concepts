package Animal_simulation;

public class Animal {
    String name;
    int age;
    Animal(String name,int age){
            this.name =name;
            this.age=age;
    }
    public void makeSound(){
        System.out.println(name+"makes a generic sound." +" Of age: "+age);
    }

}
