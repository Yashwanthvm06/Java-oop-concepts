package Shapes;

public class Main {
    public static void main(String[] args) {
        Shape re=new Rectangle(10.0D,20.0D);
        Shape ci=new Circle(4.00D);
        Shape tri=new Triangle(3.00D,4.00D,5.00D);
        display("Rectangle", re);
        display("Circle", ci);
        display("Triangle", tri);
    }
    private static void display(String name,Shape shape){
        System.out.println(name+" - Area: "+shape.calculateArea()+", Perimeter: "+shape.calculatePerimeter());
    }
}
