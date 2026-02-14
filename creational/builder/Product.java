package creational.builder;
public class Product {
    private String name; private double price;
    public Product(String n,double p){ name=n; price=p; }
    public void show(){ System.out.println(name+" Rp"+price); }
}