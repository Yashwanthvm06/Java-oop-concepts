package Animal_simulation;

public class Dog extends Animal{
    Dog(String name,int age){
        super(name,age);
    }

    @Override
    public void makeSound() {
        System.out.println(name+" makes sound of woof! woof!"+" It's age is : "+ age);
    }
    public void dogaction(){
        System.out.println(name+" fetches the ball!");
    }
}
