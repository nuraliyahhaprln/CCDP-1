package creational.objectpool;
import java.util.*;
public class ConnectionPool {
    private List<String> pool = new ArrayList<>();
    public ConnectionPool(){
        pool.add("Conn1"); pool.add("Conn2");
    }
    public String getConnection(){
        return pool.isEmpty()? "No Connection": pool.remove(0);
    }
}