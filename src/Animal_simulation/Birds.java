package Animal_simulation;

public class Birds extends Animal {
    Birds(String name,int age){
        super(name,age);
    }
    @Override
    public void makeSound(){
        System.out.println(name+" chirps" +" It's age is "+age);
    }
    public void birdaction(){
        System.out.println(name+" flys in the sky!!");
    }
}
