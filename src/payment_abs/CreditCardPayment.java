package payment_abs;

public class CreditCardPayment extends Payment{
    @Override
    public void processPayment()
    {
        System.out.println("Processing through Credit Card");
    }

}
