public class Invoice_ex3 {
    private String id; private double val;
    public Invoice_ex3(String id, double val) { this.id = id; this.val = val; }
    public String getId() { return id; }
    @Override
    public String toString() { return "Ma HD: " + id + " | So tien: " + String.format("%,.2f", val); }
}