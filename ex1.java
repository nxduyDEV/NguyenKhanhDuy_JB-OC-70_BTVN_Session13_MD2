import java.util.LinkedList;
import java.util.Scanner;
public class ex1 {
    public static void main(String[] args) {
        LinkedList<Person_ex1> userList = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        do {
            System.out.println("\n--- Quan Ly Nguoi Dung ---");
            System.out.println("1. Them nguoi dung");
            System.out.println("2. Xoa nguoi dung");
            System.out.println("3. Danh sach nguoi dung");
            System.out.println("4. Thoat");
            System.out.print("Chon (1-4): ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt(); scanner.nextLine();
            } else {
                System.out.println("-> Loi: Vui long nhap so nguyen.");
                scanner.nextLine(); continue;
            }
            switch (choice) {
                case 1:
                    System.out.print("Ten: "); String name = scanner.nextLine();
                    System.out.print("Email: "); String email = scanner.nextLine();
                    System.out.print("SDT: "); String phone = scanner.nextLine();
                    userList.add(new Person_ex1(name, email, phone));
                    System.out.println("-> Them thanh cong.");
                    break;
                case 2:
                    System.out.print("Email can xoa: "); String emailToDelete = scanner.nextLine();
                    boolean isRemoved = userList.removeIf(p -> p.getEmail().equalsIgnoreCase(emailToDelete));
                    System.out.println(isRemoved ? "-> Xoa thanh cong." : "-> Loi: Khong tim thay email.");
                    break;
                case 3:
                    if (userList.isEmpty()) { System.out.println("-> Danh sach trong."); } 
                    else {
                        for (int i = 0; i < userList.size(); i++)
                            System.out.println("[" + i + "] " + userList.get(i).toString());
                    }
                    break;
                case 4:
                    System.out.println("-> Da thoat.");
                    break;
                default:
                    System.out.println("-> Loi: Chon tu 1 den 4.");
            }
        } while (choice != 4);
        scanner.close();
    }
}