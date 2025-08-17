package Animal_simulation;

public class Main {
    public static void main(String[] args) {
        Animal [] animals={new Dog("Mani",13),   new Cat("Belle",14),   new Birds("pigeon",10),};
        for(Animal ani:animals)
        {
            ani.makeSound();
        }
        System.out.println();
        System.out.println("Actions using (polymorphism) : ");
        // to access the childs method we need casting
        ((Dog)animals[0]).dogaction();
        ((Cat)animals[1]).cataction();
        ((Birds)animals[2]).birdaction();
    }
}
