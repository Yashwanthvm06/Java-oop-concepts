package abst_task;

public class Main {
    public static void main(String[] args) {
        Shape ci=new Circle(5.00D,"Yellow");
        System.out.println();
        System.out.println( ci.calculatearea());
        System.out.println();
        Shape re=new Rectangle(2.00D,3.00D,"Blue");
        System.out.println(re.calculatearea());
    }
}
