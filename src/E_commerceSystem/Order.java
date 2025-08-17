package E_commerceSystem;

public class Order extends Platform{
    String product;
    double price;
    Order(String site_name,String product,double price){
super(site_name);
this.product=product;
this.price=price;
    }
    public void productinfo(){
        System.out.println("Order created: "+product+"\nAmount: ₹"+price);
    }

}
