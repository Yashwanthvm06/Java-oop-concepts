package Employe_payement;

public class Permanent_employee extends Employee_payment{
    float monthly_sal;
    Permanent_employee(String name,float monthly_wage){
super(name);
this.monthly_sal=monthly_wage;
    }
    @Override
    public void calculatePay(){
        salary=monthly_sal;
        System.out.println(e_name + " is a Permanent Employee and has salary: " + salary);
    }
}
