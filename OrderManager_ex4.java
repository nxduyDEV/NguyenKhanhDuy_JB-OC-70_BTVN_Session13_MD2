import java.util.ArrayList;
public class OrderManager_ex4 implements Manage_ex4<Order_ex4> {
    private ArrayList<Order_ex4> list = new ArrayList<>();
    @Override
    public void add(Order_ex4 item) { list.add(item); System.out.println("-> Them thanh cong: " + item.getId()); }
    @Override
    public void update(int index, Order_ex4 item) {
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