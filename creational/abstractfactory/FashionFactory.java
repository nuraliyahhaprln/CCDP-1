package creational.abstractfactory;
public class FashionFactory implements ProductFactory {
    public Product createProduct(){ return new Sepatu(); }
}