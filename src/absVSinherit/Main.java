package absVSinherit;

public class Main {
    public static void main(String[] args) {
//        Machine bike=new Bike(); for abstract class
//        bike.poweron();
//        bike.run();
//        Engine bike2=new Bike(); for interface
//        bike2.start();
        Bike bi = new Bike();
        bi.start();
        bi.run();
        bi.poweron();
    }
}
