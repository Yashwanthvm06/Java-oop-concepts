package Shapes;

public class Circle extends Shape{
    double ci_radius;
    Circle(double radius){
        this.ci_radius=validate(radius,"Radius");
    }
    @Override
    public double calculateArea(){
        return Math.PI*ci_radius*ci_radius;
    }
    @Override
    public double calculatePerimeter(){
        return 2*Math.PI*ci_radius;
    }
}
