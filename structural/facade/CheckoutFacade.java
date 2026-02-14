package structural.facade;
class OrderService{ void create(){ System.out.println("Order dibuat"); }}
class PaymentService{ void pay(){ System.out.println("Bayar diproses"); }}
class ShippingService{ void ship(){ System.out.println("Dikirim"); }}
public class CheckoutFacade{
    OrderService o=new OrderService();
    PaymentService p=new PaymentService();
    ShippingService s=new ShippingService();
    public void complete(){ o.create(); p.pay(); s.ship(); }
}