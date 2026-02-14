package behavioral.strategy;
public class EWallet implements PaymentStrategy{
    public void pay(double amount){
        System.out.println("Bayar "+amount+" via EWallet");
    }
}