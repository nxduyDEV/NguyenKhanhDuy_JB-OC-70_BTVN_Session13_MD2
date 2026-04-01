import java.util.ArrayList;
import java.util.Scanner;

// 1. Khởi tạo interface Manage với Generic type <T>
interface Manage<T> {
    void add(T item);
    void update(int index, T item);
    void delete(int index);
    void display();
}

// 2. Lớp Invoice chứa thông tin hóa đơn
class Invoice {
    private String invoiceId;
    private double amount;

    public Invoice(String invoiceId, double amount) {
        this.invoiceId = invoiceId;
        this.amount = amount;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Mã hóa đơn: " + invoiceId + " | Số tiền: " + String.format("%,.2f", amount) + " VNĐ";
    }
}

// 3. Lớp InvoiceManager triển khai interface Manage<Invoice>
class InvoiceManager implements Manage<Invoice> {
    private ArrayList<Invoice> invoiceList;

    public InvoiceManager() {
        invoiceList = new ArrayList<>();
    }

    @Override
    public void add(Invoice item) {
        invoiceList.add(item);
        System.out.println("-> Đã thêm hóa đơn: " + item.getInvoiceId());
    }

    @Override
    public void update(int index, Invoice item) {
        if (index >= 0 && index < invoiceList.size()) {
            invoiceList.set(index, item);
            System.out.println("-> Đã cập nhật hóa đơn thành công!");
        } else {
            System.out.println("-> Lỗi: ID (chỉ số) không hợp lệ.");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < invoiceList.size()) {
            Invoice removedInvoice = invoiceList.remove(index);
            System.out.println("-> Đã xóa hóa đơn: " + removedInvoice.getInvoiceId());
        } else {
            System.out.println("-> Lỗi: ID (chỉ số) không hợp lệ.");
        }
    }

    @Override
    public void display() {
        if (invoiceList.isEmpty()) {
            System.out.println("-> Danh sách hóa đơn hiện đang trống.");
        } else {
            for (int i = 0; i < invoiceList.size(); i++) {
                System.out.println("[ID: " + i + "] " + invoiceList.get(i).toString());
            }
        }
    }
}

// 4. Lớp chính chứa chương trình và menu
public class ex3 {
    public static void main(String[] args) {
        InvoiceManager manager = new InvoiceManager();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n========== QUẢN LÝ HÓA ĐƠN ==========");
            System.out.println("1. Thêm hóa đơn");
            System.out.println("2. Sửa hóa đơn");
            System.out.println("3. Xóa hóa đơn");
            System.out.println("4. Hiển thị danh sách hóa đơn");
            System.out.println("5. Thoát");
            System.out.print("Vui lòng chọn chức năng (1-5): ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Xóa bộ nhớ đệm
            } else {
                System.out.println("-> Lỗi: Vui lòng nhập một số nguyên!");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("\n--- THÊM HÓA ĐƠN ---");
                    System.out.print("Nhập mã hóa đơn: ");
                    String id = scanner.nextLine();
                    System.out.print("Nhập số tiền: ");
                    if (scanner.hasNextDouble()) {
                        double amount = scanner.nextDouble();
                        scanner.nextLine(); // Xóa bộ nhớ đệm
                        manager.add(new Invoice(id, amount));
                    } else {
                        System.out.println("-> Lỗi: Số tiền không hợp lệ.");
                        scanner.nextLine();
                    }
                    break;

                case 2:
                    System.out.println("\n--- SỬA HÓA ĐƠN ---");
                    manager.display();
                    System.out.print("Nhập ID (chỉ số) của hóa đơn cần sửa: ");
                    if (scanner.hasNextInt()) {
                        int updateIndex = scanner.nextInt();
                        scanner.nextLine(); // Xóa bộ nhớ đệm
                        
                        System.out.print("Nhập mã hóa đơn mới: ");
                        String newId = scanner.nextLine();
                        System.out.print("Nhập số tiền mới: ");
                        if (scanner.hasNextDouble()) {
                            double newAmount = scanner.nextDouble();
                            scanner.nextLine(); // Xóa bộ nhớ đệm
                            manager.update(updateIndex, new Invoice(newId, newAmount));
                        } else {
                            System.out.println("-> Lỗi: Số tiền không hợp lệ.");
                            scanner.nextLine();
                        }
                    } else {
                        System.out.println("-> Lỗi: ID phải là một số nguyên.");
                        scanner.nextLine();
                    }
                    break;

                case 3:
                    System.out.println("\n--- XÓA HÓA ĐƠN ---");
                    manager.display();
                    System.out.print("Nhập ID (chỉ số) của hóa đơn cần xóa: ");
                    if (scanner.hasNextInt()) {
                        int deleteIndex = scanner.nextInt();
                        scanner.nextLine(); // Xóa bộ nhớ đệm
                        manager.delete(deleteIndex);
                    } else {
                        System.out.println("-> Lỗi: ID phải là một số nguyên.");
                        scanner.nextLine();
                    }
                    break;

                case 4:
                    System.out.println("\n--- DANH SÁCH HÓA ĐƠN ---");
                    manager.display();
                    break;

                case 5:
                    System.out.println("-> Đã thoát chương trình quản lý hóa đơn. Tạm biệt!");
                    break;

                default:
                    System.out.println("-> Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 5.");
            }
        } while (choice != 5);

        scanner.close();
    }
}