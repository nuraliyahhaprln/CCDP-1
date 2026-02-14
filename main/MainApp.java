package main;

import creational.abstractfactory.*;
import behavioral.strategy.*;
import structural.adapter.Payment;
import structural.adapter.PaymentAdapter;
import structural.facade.*;
import behavioral.command.*;
import creational.builder.ProductBuilder;
import structural.composite.*;
import behavioral.observer.Observer;
import behavioral.observer.Customer;
import behavioral.observer.ProductStock;
import creational.objectpool.ConnectionPool;
import behavioral.state.*;
import structural.decorator.BasicProduct;

public class MainApp {

    public static void main(String[] args) {

        // ================= ABSTRACT FACTORY =================
        System.out.println("=== Abstract Factory ===");
        ProductFactory factory = new ElektronikFactory();
        factory.createProduct().display();

        // ================= STRATEGY =================
        System.out.println("\n=== Strategy ===");
        PaymentContext ctx = new PaymentContext();
        ctx.setStrategy(new EWallet());
        ctx.execute(150000);

        // ================= FACADE =================
        System.out.println("\n=== Facade ===");
        CheckoutFacade facade = new CheckoutFacade();
        facade.complete();

        // ================= COMMAND =================
        System.out.println("\n=== Command ===");
        OrderService orderService = new OrderService();

        Command checkout = new CheckoutCommand(orderService);
        Command cancel = new CancelCommand(orderService);

        UserAction user = new UserAction();

        user.setCommand(checkout);
        user.click();

        user.setCommand(cancel);
        user.click();

        // ================= ADAPTER =================
        System.out.println("\n=== Adapter ===");
        Payment payment = new PaymentAdapter();
        payment.pay();

        // ================= OBSERVER =================
        System.out.println("\n=== Observer ===");
        ProductStock stock = new ProductStock();

        Observer c1 = new Customer("Alya");
        Observer c2 = new Customer("Budi");

        stock.addObserver(c1);
        stock.addObserver(c2);

        stock.setStock("Produk Laptop tersedia kembali!");

        // ================= BUILDER =================
        System.out.println("\n=== Builder ===");
        creational.builder.Product builderProduct = new ProductBuilder()
                .setName("Laptop Gaming")
                .setPrice(1500000)
                .build();
        builderProduct.show();

        // ================= COMPOSITE =================
        System.out.println("\n=== Composite ===");
        Component laptop = new Leaf("Laptop");
        Component mouse = new Leaf("Mouse");
        Component keyboard = new Leaf("Keyboard");

        Composite kategoriElektronik = new Composite("Kategori Elektronik");

        kategoriElektronik.add(laptop);
        kategoriElektronik.add(mouse);
        kategoriElektronik.add(keyboard);

        kategoriElektronik.show();

        // ================= OBJECT POOL =================
        System.out.println("\n=== Object Pool ===");
        ConnectionPool pool = new ConnectionPool();
        System.out.println(pool.getConnection());
        System.out.println(pool.getConnection());
        System.out.println(pool.getConnection());

        // ================= STATE =================
        System.out.println("\n=== State ===");
        OrderContext orderStateContext = new OrderContext();
        orderStateContext.setState(new OrderState() {
            @Override
            public void handle(OrderContext ctx) {
                System.out.println("Order sedang diproses");
            }
        });
        orderStateContext.request();

        // ================= DECORATOR =================
        System.out.println("\n=== Decorator ===");
        structural.decorator.Product decoratorProduct = new structural.decorator.BasicProduct();
        System.out.println("Harga produk: " + decoratorProduct.price());
    }
}
