package behavioral.command;

public class CheckoutCommand implements Command {

    private OrderService orderService;

    public CheckoutCommand(OrderService orderService) {
        this.orderService = orderService;
    }

    public void execute() {
        orderService.checkout();
    }
}
