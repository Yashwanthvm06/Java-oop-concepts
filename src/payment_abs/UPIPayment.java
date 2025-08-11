package payment_abs;

public class UPIPayment extends Payment{
   @Override
    public void processPayment()
    {
        System.out.println("Processing through UPI");
    }
}
