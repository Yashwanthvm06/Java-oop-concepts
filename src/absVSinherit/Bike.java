package absVSinherit;

public class Bike extends Machine implements Engine{
    @Override
    void run() {
        System.out.println("bike is running");
    }
    @Override
    public void start()
    {
        System.out.println("engine is started");
    }
}
