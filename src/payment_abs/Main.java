package payment_abs;

public class Main {
    public static void main(String[] args) {
        Payment doing = new CreditCardPayment();
        Payment doing_online=new UPIPayment();
        doing_online.processPayment();
        doing.processPayment();
        Payment.receipt();
    }
}
