import java.util.ArrayList;
import java.util.Scanner;

// 1. Tạo interface Manage với Generic type <T>
interface Manage<T> {
    void add(T item);
    void update(int index, T item);
    void delete(int index);
    void display();
}

// 2. Lớp Order chứa thông tin đơn hàng
class Order {
    private String orderId;
    private String customerName;

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public String toString() {
        return "Mã ĐH: " + orderId + " | Tên khách hàng: " + customerName;
    }
}

// 3. Lớp OrderManager triển khai interface Manage<Order>
class OrderManager implements Manage<Order> {
    // Sử dụng ArrayList để lưu trữ danh sách đơn hàng
    private ArrayList<Order> orderList;

    public OrderManager() {
        orderList = new ArrayList<>();
    }

    @Override
    public void add(Order item) {
        orderList.add(item);
        System.out.println("-> Đã thêm đơn hàng: " + item.getOrderId());
    }

    @Override
    public void update(int index, Order item) {
        if (index >= 0 && index < orderList.size()) {
            orderList.set(index, item);
            System.out.println("-> Đã cập nhật đơn hàng thành công!");
        } else {
            System.out.println("-> Lỗi: ID (chỉ số) không hợp lệ.");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < orderList.size()) {
            Order removedOrder = orderList.remove(index);
            System.out.println("-> Đã xóa đơn hàng: " + removedOrder.getOrderId());
        } else {
            System.out.println("-> Lỗi: ID (chỉ số) không hợp lệ.");
        }
    }

    @Override
    public void display() {
        if (orderList.isEmpty()) {
            System.out.println("-> Danh sách đơn hàng hiện đang trống.");
        } else {
            for (int i = 0; i < orderList.size(); i++) {
                System.out.println("[ID: " + i + "] " + orderList.get(i).toString());
            }
        }
    }
}

// 4. Lớp chính chứa menu điều khiển
public class ex4 {
    public static void main(String[] args) {
        OrderManager manager = new OrderManager();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n========== QUẢN LÝ ĐƠN HÀNG ==========");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa thông tin đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. Hiển thị danh sách đơn hàng");
            System.out.println("5. Thoát");
            System.out.print("Vui lòng chọn chức năng (1-5): ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Xóa bộ nhớ đệm
            } else {
                System.out.println("-> Lỗi: Vui lòng nhập một số nguyên!");
                scanner.nextLine(); // Bỏ qua dữ liệu nhập sai
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("\n--- THÊM ĐƠN HÀNG ---");
                    System.out.print("Nhập mã đơn hàng: ");
                    String orderId = scanner.nextLine();
                    System.out.print("Nhập tên khách hàng: ");
                    String customerName = scanner.nextLine();
                    manager.add(new Order(orderId, customerName));
                    break;

                case 2:
                    System.out.println("\n--- SỬA ĐƠN HÀNG ---");
                    manager.display();
                    System.out.print("Nhập ID (chỉ số) của đơn hàng cần sửa: ");
                    if (scanner.hasNextInt()) {
                        int updateIndex = scanner.nextInt();
                        scanner.nextLine(); // Xóa bộ đệm
                        
                        System.out.print("Nhập mã đơn hàng mới: ");
                        String newOrderId = scanner.nextLine();
                        System.out.print("Nhập tên khách hàng mới: ");
                        String newCustomerName = scanner.nextLine();
                        
                        manager.update(updateIndex, new Order(newOrderId, newCustomerName));
                    } else {
                        System.out.println("-> Lỗi: ID phải là một số nguyên.");
                        scanner.nextLine();
                    }
                    break;

                case 3:
                    System.out.println("\n--- XÓA ĐƠN HÀNG ---");
                    manager.display();
                    System.out.print("Nhập ID (chỉ số) của đơn hàng cần xóa: ");
                    if (scanner.hasNextInt()) {
                        int deleteIndex = scanner.nextInt();
                        scanner.nextLine(); // Xóa bộ đệm
                        manager.delete(deleteIndex);
                    } else {
                        System.out.println("-> Lỗi: ID phải là một số nguyên.");
                        scanner.nextLine();
                    }
                    break;

                case 4:
                    System.out.println("\n--- DANH SÁCH ĐƠN HÀNG ---");
                    manager.display();
                    break;

                case 5:
                    System.out.println("-> Đã thoát chương trình quản lý đơn hàng. Tạm biệt!");
                    break;

                default:
                    System.out.println("-> Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 5.");
            }
        } while (choice != 5);

        scanner.close();
    }
}