package structural.adapter;

public class PaymentAdapter implements Payment {

    private OldPaymentSystem oldSystem;

    public PaymentAdapter() {
        oldSystem = new OldPaymentSystem();
    }

    @Override
    public void pay() {
        oldSystem.makePayment();
    }
}
