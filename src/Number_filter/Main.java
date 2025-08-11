package Number_filter;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nus = new int[6];
        for (int i = 0; i < 6; i++) {
            nus[i] = sc.nextInt();
        }
        System.out.print("even: ");
        NumberFilter neven=(n)->n%2==0;
        filterd(neven,nus);
        System.out.print("odd: ");
        NumberFilter nodd=(n)->n%2!=0;
        filterd(nodd,nus);
    }
        public static void filterd(NumberFilter is, int[] arr) {
            for (int n : arr) {
                if(is.filter(n)){
                    System.out.print(n+" ");
                }
            }
        }
    }
