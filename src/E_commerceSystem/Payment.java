package E_commerceSystem;

public class Payment extends Order{
    String payment_method;
    Payment(String site_name,String product,double price,String payment_method ){
        super(site_name,product,price);
        this.payment_method=payment_method;
    }
    public void pay_method(){
        System.out.println("Payment done via "+payment_method+" for ₹"+price);
    }
}
