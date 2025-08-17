package Shapes;

public class Rectangle extends Shape{
    double re_length;
    double re_breadth;
        Rectangle(double length,double breadth){
            this.re_length=validate(length,"Length");
            this.re_breadth=validate(breadth,"Breadth");
        }
    @Override
    public double calculateArea(){
    return re_length*re_breadth;
    }
    @Override
    public double calculatePerimeter(){
    return (re_length==0 || re_breadth==0) ? 0 : 2*(re_length+re_breadth);
    }

}
