package Function_intrfc_string;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String[] topass=new String[5];
        for(int i=0;i<5;i++)
        {
            topass[i]=sc.next();
        }
        System.out.print("String start with a: ");
        String_filter astart=(str)->str.startsWith("a");
        filter(astart,topass);
        System.out.println();
        System.out.println("String more than 5 char: ");
        String_filter lengthmore5=(str)-> str.length()<5;
        filter(lengthmore5,topass);

    }
    public static void filter(String_filter is, String[] topass){
for(String word:topass)
{
    if(is.check(word)){
        System.out.print(word+" ");
    }
}
    }
}
