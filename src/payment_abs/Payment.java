package payment_abs;

public abstract class Payment {
    abstract void processPayment();
    public static void receipt()
    {
        System.out.println("Payment complete");
    }
}
