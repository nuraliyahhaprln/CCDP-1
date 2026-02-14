package creational.abstractfactory;
public class ElektronikFactory implements ProductFactory {
    public Product createProduct(){ return new Laptop(); }
}