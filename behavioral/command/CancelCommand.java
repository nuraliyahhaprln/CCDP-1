package behavioral.command;

public class CancelCommand implements Command {

    private OrderService orderService;

    public CancelCommand(OrderService orderService) {
        this.orderService = orderService;
    }

    public void execute() {
        orderService.cancelOrder();
    }
}
