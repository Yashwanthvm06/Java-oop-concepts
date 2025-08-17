package Employe_payement;

public class Employee_payment {
    String e_name;
    Float salary;
     Employee_payment(String name){
this.e_name=name;
    }
    public void calculatePay(){
        System.out.println("Salary of "+e_name+" : ");
    }
}
