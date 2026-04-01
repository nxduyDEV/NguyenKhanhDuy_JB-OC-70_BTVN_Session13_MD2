import java.util.ArrayList;
import java.util.Scanner;

// 1. Khởi tạo interface Manage với Generic type <T>
interface Manage<T> {
    void add(T item);
    void update(int index, T item);
    void delete(int index);
    void display();
}

// 2. Lớp Student chứa thông tin sinh viên
class Student {
    private String name;

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}

// 3. Lớp AttendanceManager triển khai interface Manage<Student>
class AttendanceManager implements Manage<Student> {
    // Sử dụng ArrayList để lưu trữ danh sách sinh viên
    private ArrayList<Student> studentList;

    public AttendanceManager() {
        studentList = new ArrayList<>();
    }

    @Override
    public void add(Student item) {
        studentList.add(item);
        System.out.println("-> Đã thêm sinh viên: " + item.getName());
    }

    @Override
    public void update(int index, Student item) {
        if (index >= 0 && index < studentList.size()) {
            studentList.set(index, item);
            System.out.println("-> Đã cập nhật thành công!");
        } else {
            System.out.println("-> Lỗi: ID (chỉ số) không hợp lệ.");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < studentList.size()) {
            Student removedStudent = studentList.remove(index);
            System.out.println("-> Đã xóa sinh viên: " + removedStudent.getName());
        } else {
            System.out.println("-> Lỗi: ID (chỉ số) không hợp lệ.");
        }
    }

    @Override
    public void display() {
        if (studentList.isEmpty()) {
            System.out.println("-> Danh sách điểm danh hiện đang trống.");
        } else {
            for (int i = 0; i < studentList.size(); i++) {
                // Hiển thị chỉ số (index) để người dùng dễ dàng chọn khi sửa/xóa
                System.out.println("[ID: " + i + "] Tên sinh viên: " + studentList.get(i).toString());
            }
        }
    }
}

// 4. Lớp chính chứa menu điều khiển
public class ex2 {
    public static void main(String[] args) {
        AttendanceManager manager = new AttendanceManager();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n========== QUẢN LÝ ĐIỂM DANH ==========");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa thông tin sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị danh sách");
            System.out.println("5. Thoát");
            System.out.print("Vui lòng chọn chức năng (1-5): ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Xóa bộ đệm
            } else {
                System.out.println("-> Lỗi: Vui lòng nhập một số nguyên!");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("\n--- THÊM SINH VIÊN ---");
                    System.out.print("Nhập tên sinh viên: ");
                    String name = scanner.nextLine();
                    manager.add(new Student(name));
                    break;

                case 2:
                    System.out.println("\n--- SỬA THÔNG TIN ---");
                    manager.display();
                    System.out.print("Nhập ID (chỉ số) của sinh viên cần sửa: ");
                    if (scanner.hasNextInt()) {
                        int updateIndex = scanner.nextInt();
                        scanner.nextLine(); // Xóa bộ đệm
                        System.out.print("Nhập tên mới: ");
                        String newName = scanner.nextLine();
                        manager.update(updateIndex, new Student(newName));
                    } else {
                        System.out.println("-> ID phải là một số nguyên.");
                        scanner.nextLine();
                    }
                    break;

                case 3:
                    System.out.println("\n--- XÓA SINH VIÊN ---");
                    manager.display();
                    System.out.print("Nhập ID (chỉ số) của sinh viên cần xóa: ");
                    if (scanner.hasNextInt()) {
                        int deleteIndex = scanner.nextInt();
                        scanner.nextLine(); // Xóa bộ đệm
                        manager.delete(deleteIndex);
                    } else {
                        System.out.println("-> ID phải là một số nguyên.");
                        scanner.nextLine();
                    }
                    break;

                case 4:
                    System.out.println("\n--- DANH SÁCH ĐIỂM DANH ---");
                    manager.display();
                    break;

                case 5:
                    System.out.println("-> Đã thoát chương trình. Tạm biệt!");
                    break;

                default:
                    System.out.println("-> Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 5.");
            }
        } while (choice != 5);

        scanner.close();
    }
}