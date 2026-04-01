import java.util.Scanner;
public class ex3 {
    public static void main(String[] args) {
        InvoiceManager_ex3 mgr = new InvoiceManager_ex3();
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        do {
            System.out.println("\n--- Quan Ly Hoa Don ---");
            System.out.println("1. Them hoa don");
            System.out.println("2. Sua hoa don");
            System.out.println("3. Xoa hoa don");
            System.out.println("4. Danh sach hoa don");
            System.out.println("5. Thoat");
            System.out.print("Chon (1-5): ");
            if (sc.hasNextInt()) { choice = sc.nextInt(); sc.nextLine(); }
            else { System.out.println("-> Loi: Vui long nhap so nguyen."); sc.nextLine(); continue; }
            switch (choice) {
                case 1:
                    System.out.print("Ma HD: "); String id = sc.nextLine();
                    System.out.print("So tien: ");
                    if (sc.hasNextDouble()) { mgr.add(new Invoice_ex3(id, sc.nextDouble())); sc.nextLine(); }
                    else { System.out.println("-> Loi: So tien khong hop le."); sc.nextLine(); }
                    break;
                case 2:
                    mgr.display(); System.out.print("ID can sua: ");
                    if (sc.hasNextInt()) {
                        int idx = sc.nextInt(); sc.nextLine();
                        System.out.print("Ma HD moi: "); String nId = sc.nextLine();
                        System.out.print("So tien moi: ");
                        if (sc.hasNextDouble()) { mgr.update(idx, new Invoice_ex3(nId, sc.nextDouble())); sc.nextLine(); }
                        else { System.out.println("-> Loi: So tien khong hop le."); sc.nextLine(); }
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