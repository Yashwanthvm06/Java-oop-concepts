package Employe_payement;

public class Main {
    public static void main(String[] args) {
        Employee_payment emp1=new Employee_payment("yash");
        emp1.calculatePay();
        COntract_employee co_emp1=new COntract_employee("Yashwa",10,900.00f);
        co_emp1.calculatePay();
        Permanent_employee pe_emp1=new Permanent_employee("yashwanth",98000.00f);
        pe_emp1.calculatePay();
    }
}
