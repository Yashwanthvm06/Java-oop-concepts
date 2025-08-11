package abst_task;

public class Circle extends Shape {
    double radius;
    Circle(double rad ,String co) {
        super(co);
        this.radius=rad;
        System.out.print("Circle with radius: "+radius +" of color : "+co);
    }
    @Override
    public double calculatearea(){
return Math.PI*radius*radius;
}
}
