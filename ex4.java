import java.util.Scanner;
public class ex4 {
    public static void main(String[] args) {
        OrderManager_ex4 mgr = new OrderManager_ex4();
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        do {
            System.out.println("\n--- Quan Ly Don Hang ---");
            System.out.println("1. Them don hang");
            System.out.println("2. Sua don hang");
            System.out.println("3. Xoa don hang");
            System.out.println("4. Danh sach don hang");
            System.out.println("5. Thoat");
            System.out.print("Chon (1-5): ");
            if (sc.hasNextInt()) { choice = sc.nextInt(); sc.nextLine(); }
            else { System.out.println("-> Loi: Vui long nhap so nguyen."); sc.nextLine(); continue; }
            switch (choice) {
                case 1:
                    System.out.print("Ma DH: "); String id = sc.nextLine();
                    System.out.print("Khach hang: "); String n = sc.nextLine();
                    mgr.add(new Order_ex4(id, n));
                    break;
                case 2:
                    mgr.display(); System.out.print("ID can sua: ");
                    if (sc.hasNextInt()) {
                        int idx = sc.nextInt(); sc.nextLine();
                        System.out.print("Ma DH moi: "); String nId = sc.nextLine();
                        System.out.print("Khach moi: "); String nN = sc.nextLine();
                        mgr.update(idx, new Order_ex4(nId, nN));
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