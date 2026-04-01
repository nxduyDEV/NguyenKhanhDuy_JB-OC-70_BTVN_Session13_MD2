import java.util.Scanner;
public class ex2 {
    public static void main(String[] args) {
        AttendanceManager_ex2 mgr = new AttendanceManager_ex2();
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        do {
            System.out.println("\n--- Quan Ly Diem Danh ---");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Sua thong tin");
            System.out.println("3. Xoa sinh vien");
            System.out.println("4. Danh sach sinh vien");
            System.out.println("5. Thoat");
            System.out.print("Chon (1-5): ");
            if (sc.hasNextInt()) { choice = sc.nextInt(); sc.nextLine(); }
            else { System.out.println("-> Loi: Vui long nhap so nguyen."); sc.nextLine(); continue; }
            switch (choice) {
                case 1:
                    System.out.print("Ten: ");
                    mgr.add(new Student_ex2(sc.nextLine()));
                    break;
                case 2:
                    mgr.display(); System.out.print("ID can sua: ");
                    if (sc.hasNextInt()) {
                        int idx = sc.nextInt(); sc.nextLine();
                        System.out.print("Ten moi: "); mgr.update(idx, new Student_ex2(sc.nextLine()));
                    } else { System.out.println("-> Loi: ID phai la so nguyen."); sc.nextLine(); }
                    break;
                case 3:
                    mgr.display(); System.out.print("ID can xoa: ");
                    if (sc.hasNextInt()) { mgr.delete(sc.nextInt()); sc.nextLine(); }
                    else { System.out.println("-> Loi: ID phai la so nguyen."); sc.nextLine(); }
                    break;
                case 4: mgr.display(); break;
                case 5: System.out.println("-> Da thoat."); break;
                default: System.out.println("-> Loi: Chon tu 1 den 5.");
            }
        } while (choice != 5);
        sc.close();
    }
}