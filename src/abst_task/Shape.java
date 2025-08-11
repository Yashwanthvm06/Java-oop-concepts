package abst_task;

public abstract class Shape {
    String color;
   abstract double calculatearea();
    Shape(String co){
        this.color=co;
        System.out.println("color of this shape is "+co);
    }
}

