package Animal_simulation;

public class Cat extends Animal{
    Cat(String name,int age){
        super(name,age);
    }

    @Override
    public void makeSound() {
        System.out.println(name+ " says meow!."+" It's age is : "+age);
    }
    public void cataction(){
        System.out.println(name+" scratches the wall");
    }
}
