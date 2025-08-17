package Shapes;

abstract class Shape {
    abstract double calculateArea();
    abstract double calculatePerimeter();
    protected double validate(double value,String name){
       if(value<=0){ System.out.println("Invalid " + name + ". Setting to 0.");
        return 0;
    }
        return value;
    }
}
