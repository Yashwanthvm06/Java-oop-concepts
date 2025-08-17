package Employe_payement;

public class COntract_employee extends Employee_payment {
    int worked_hours;
    float wage_hour;
    COntract_employee(String name, int hours_worked,float hour_wage) {
        super(name);
        this.worked_hours=hours_worked;
        this.wage_hour=hour_wage;
    }
    @Override
    public void calculatePay(){
salary=wage_hour*worked_hours;
        System.out.println(e_name + " is a Contract Employee and has salary: " + salary);
    }
}
