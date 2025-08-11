package task2;

public class Tesla implements Car,Vehicle{
    @Override
    public void start() {
        System.out.println("Tesla is starting");
    }

    @Override
    public void drive() {
        System.out.println("Im going to drive tesla");
    }
}
