package Function_interface;
import java.util.*;
public class Main {
    public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int a1= sc.nextInt();
            int b1= sc.nextInt();
            Calculator add=(a,b)->a+b;
            Calculator sub=(a,b)->a-b;
            Calculator mul=(a,b)->a*b;
            Calculator div=(a,b)->a/b;
        System.out.println(add.calculate(a1,b1));
        System.out.println(sub.calculate(a1,b1));
        System.out.println(mul.calculate(a1,b1));
        System.out.println(div.calculate(a1,b1));
    }
}
