package Encapsu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        BankAccount b=new BankAccount();
        b.setbal(200.0D);
        b.setaccno("XXXXXXXXX0998");
        b.setacname("Yashwanth");
        System.out.println(b.getbal());
        System.out.println(b.getaccno());
        System.out.println(b.getacnmae());
        b.deposity(2002.0D);
        System.out.println(b.getbal());
        b.withdraw(1002.2D);
        System.out.println(b.getbal());
    }
}
