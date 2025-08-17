package E_commerceSystem;

public class Main {
    public static void main(String[] args) {
        Payment item1=new Payment("ShopEasy","Wireless Mouse",799.0f,"UPI");
        item1.site_info();
        item1.productinfo();
        item1.pay_method();
    }
}
