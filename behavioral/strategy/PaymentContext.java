package behavioral.strategy;
public class PaymentContext{
    private PaymentStrategy strategy;
    public void setStrategy(PaymentStrategy s){ strategy=s; }
    public void execute(double amount){ strategy.pay(amount); }
}