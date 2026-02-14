package behavioral.state;

public class OrderContext {

    private OrderState state;

    public void setState(OrderState s){
        state = s;
    }

    public void request(){
        state.handle(this);
    }
}
