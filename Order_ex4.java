public class Order_ex4 {
    private String id; private String name;
    public Order_ex4(String id, String name) { this.id = id; this.name = name; }
    public String getId() { return id; }
    @Override
    public String toString() { return "Ma DH: " + id + " | Khach hang: " + name; }
}