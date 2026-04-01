import java.util.LinkedList;
import java.util.Scanner;

// Lớp đại diện cho thực thể Người dùng
class Person {
    private String name;
    private String email;
    private String phone;

    public Person(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Tên: " + name + " | Email: " + email + " | SĐT: " + phone;
    }
}

// Lớp chính chứa chương trình
public class ex1 {
    public static void main(String[] args) {
        // Khởi tạo LinkedList để quản lý danh sách người dùng
        LinkedList<Person> userList = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            // Hiển thị Menu Console
            System.out.println("\n========== QUẢN LÝ NGƯỜI DÙNG ==========");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa người dùng theo email");
            System.out.println("3. Hiển thị danh sách người dùng");
            System.out.println("4. Thoát chương trình");
            System.out.print("Vui lòng chọn chức năng (1-4): ");

            // Kiểm tra dữ liệu nhập vào để tránh lỗi Scanner
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Xóa bộ nhớ đệm (dấu enter thừa)
            } else {
                System.out.println("-> Lỗi: Vui lòng nhập một số nguyên!");
                scanner.nextLine(); // Xóa chuỗi nhập sai
                continue;
            }

            // Xử lý các lựa chọn
            switch (choice) {
                case 1:
                    System.out.println("\n--- THÊM NGƯỜI DÙNG ---");
                    System.out.print("Nhập tên: ");
                    String name = scanner.nextLine();
                    System.out.print("Nhập email: ");
                    String email = scanner.nextLine();
                    System.out.print("Nhập số điện thoại: ");
                    String phone = scanner.nextLine();

                    Person newPerson = new Person(name, email, phone);
                    userList.add(newPerson);
                    System.out.println("-> Thêm người dùng thành công!");
                    break;

                case 2:
                    System.out.println("\n--- XÓA NGƯỜI DÙNG ---");
                    System.out.print("Nhập email của người dùng cần xóa: ");
                    String emailToDelete = scanner.nextLine();
                    
                    // Sử dụng removeIf của Java 8+ để xóa nhanh (Hoặc có thể dùng vòng lặp for)
                    boolean isRemoved = userList.removeIf(person -> person.getEmail().equalsIgnoreCase(emailToDelete));
                    
                    if (isRemoved) {
                        System.out.println("-> Đã xóa thành công người dùng có email: " + emailToDelete);
                    } else {
                        System.out.println("-> Không tìm thấy người dùng nào với email này.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- DANH SÁCH NGƯỜI DÙNG ---");
                    if (userList.isEmpty()) {
                        System.out.println("-> Danh sách hiện tại đang trống.");
                    } else {
                        for (int i = 0; i < userList.size(); i++) {
                            System.out.println("[" + (i + 1) + "] " + userList.get(i).toString());
                        }
                    }
                    break;

                case 4:
                    System.out.println("-> Đã thoát chương trình. Tạm biệt!");
                    break;

                default:
                    System.out.println("-> Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 4.");
            }
        } while (choice != 4);

        scanner.close();
    }
}