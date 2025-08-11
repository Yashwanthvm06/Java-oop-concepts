package polymorphism;

public class Main {
    public static void main(String[] args) {
        AreaCalculator area1 =new AreaCalculator();
        System.out.println(area1.calculateArea(5.00D));
        System.out.println(area1.calculateArea(10,20));
        System.out.println(area1.calculateArea(4));
    }
}
