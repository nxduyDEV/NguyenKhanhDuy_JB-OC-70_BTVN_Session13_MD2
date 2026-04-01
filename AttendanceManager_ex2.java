import java.util.ArrayList;
public class AttendanceManager_ex2 implements Manage_ex2<Student_ex2> {
    private ArrayList<Student_ex2> list = new ArrayList<>();
    @Override
    public void add(Student_ex2 item) { list.add(item); System.out.println("-> Them thanh cong: " + item.getName()); }
    @Override
    public void update(int index, Student_ex2 item) {
        if (index >= 0 && index < list.size()) { list.set(index, item); System.out.println("-> Sua thanh cong."); }
        else System.out.println("-> Loi: ID khong hop le.");
    }
    @Override
    public void delete(int index) {
        if (index >= 0 && index < list.size()) System.out.println("-> Xoa thanh cong: " + list.remove(index).getName());
        else System.out.println("-> Loi: ID khong hop le.");
    }
    @Override
    public void display() {
        if (list.isEmpty()) System.out.println("-> Danh sach trong.");
        else for (int i = 0; i < list.size(); i++) System.out.println("[" + i + "] " + list.get(i).toString());
    }
}