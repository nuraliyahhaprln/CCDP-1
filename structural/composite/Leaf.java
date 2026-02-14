package structural.composite;
public class Leaf implements Component{
    private String name;
    public Leaf(String n){ name=n; }
    public void show(){ System.out.println(name); }
}

