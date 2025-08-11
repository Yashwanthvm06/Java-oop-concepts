package polymorphism;

public class AreaCalculator {
    public int calculateArea(int side){
        return side*side;
    }
    public int calculateArea(int length,int breadth){
        return length*breadth;
    }
   public double  calculateArea(double radius){
        return Math.PI*radius*radius;
   }


}
