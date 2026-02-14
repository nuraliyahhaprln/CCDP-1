package creational.prototype;
public class ProductPrototype implements Cloneable {
    private String name;
    public ProductPrototype(String name){ this.name=name; }
    public ProductPrototype clone() throws CloneNotSupportedException{
        return (ProductPrototype) super.clone();
    }
    public void show(){ System.out.println("Prototype: "+name); }
}