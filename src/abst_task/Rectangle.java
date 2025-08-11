package abst_task;

public class Rectangle extends Shape {
    double length,breadth;
    Rectangle(double len,double bre,String co){
        super(co);
        this.breadth=bre;
        this.length=len;
        System.out.println("A rectangle of length "+length+" and breadth of "+breadth);
    }
    @Override
    public double calculatearea() {
        return length*breadth;
    }
}
