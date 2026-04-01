import java.util.ArrayList;
public class InvoiceManager_ex3 implements Manage_ex3<Invoice_ex3> {
    private ArrayList<Invoice_ex3> list = new ArrayList<>();
    @Override
    public void add(Invoice_ex3 item) { list.add(item); System.out.println("-> Them thanh cong: " + item.getId()); }
    @Override
    public void update(int index, Invoice_ex3 item) {
        if (index >= 0 && index < list.size()) { list.set(index, item); System.out.println("-> Sua thanh cong."); }
        else System.out.println("-> Loi: ID khong hop le.");
    }
    @Override
    public void delete(int index) {
        if (index >= 0 && index < list.size()) System.out.println("-> Xoa thanh cong: " + list.remove(index).getId());
        else System.out.println("-> Loi: ID khong hop le.");
    }
    @Override
    public void display() {
        if (list.isEmpty()) System.out.println("-> Danh sach trong.");
        else for (int i = 0; i < list.size(); i++) System.out.println("[" + i + "] " + list.get(i).toString());
    }
}