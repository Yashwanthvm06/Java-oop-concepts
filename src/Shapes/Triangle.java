package Shapes;

import Multi_vehicling_model.Truck;

public class Triangle extends Shape{
double a,b,c;
    Triangle(double a,double b,double c){
        this.a=validate(a,"Side a");
        this.b=validate(b,"Side b");
        this.c=validate(c,"Side c");
    }
    @Override
    public double calculateArea(){
            double s=calculatePerimeter()/2;
            return Math.sqrt(s*(s-a)*(s-b)*(s-c));
    }
    @Override
    public double calculatePerimeter(){
        return a+b+c;
    }
}
