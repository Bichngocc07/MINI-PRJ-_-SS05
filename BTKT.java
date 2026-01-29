import java.util.Scanner;

public class BTKT {
    private static String[] danhsachMSSV = new String[100];
    private static int currentSize = 0;
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- QUẢN LÝ SINH VIÊN ---");
            System.out.println("1. Hiển thị");
            System.out.println("2. Thêm mới");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xóa");
            System.out.println("5. Tìm kiếm");
            System.out.println("6. Thoát");
            System.out.println("----------------------------");
            System.out.print("Nhập lựa chọn: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    hienthi();
                    break;
                case 2:
                    themMoi();
                    break;
                case 3:
                    capNhat();
                    break;
                case 4:
                    xoa();
                    break;
                case 5:
                    timKiem();
                    break;
                case 6:
                    System.out.println("Đang thoát chương trình.....");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (choice != 6);
    }

    public static void hienthi() {
        if (currentSize == 0) {
            System.out.println("Danh sách rỗng !");
            return;
        }
        for (int i = 0; i < currentSize; i++) {
            System.out.printf("%d: %s\n", i + 1, danhsachMSSV[i]);
        }
    }

    private static String nhapMSSVHopLe() {
        while (true) {
            System.out.print("Nhập MSSV (B + 7 chữ số): ");
            String s = sc.nextLine();
            if (s.length() == 8 && (s.charAt(0) == 'B' || s.charAt(0) == 'b')) {
                boolean laSo = true;
                for (int i = 1; i < 8; i++) {
                    if (s.charAt(i) < '0' || s.charAt(i) > '9') {
                        laSo = false;
                        break;
                    }
                }
                if (laSo) return s.toUpperCase();
            }
            System.out.println("Sai định dạng! Mời nhập lại.");
        }
    }
    public static void themMoi() {
        if (currentSize >= 100) {
            System.out.println("Mảng đã đầy");
            return;
        }
        String mssv = nhapMSSVHopLe();
        danhsachMSSV[currentSize] = mssv;
        currentSize++;
        System.out.println("Thêm thành công.");
    }

    private static void capNhat() {
        System.out.print("Nhập vị trí cần sửa (0 đến " + (currentSize - 1) + "): ");
        int index = sc.nextInt();
        sc.nextLine();
        if (index >= 0 && index < currentSize) {
            danhsachMSSV[index] = nhapMSSVHopLe();
            System.out.println("Cập nhật thành công.");
        } else {
            System.out.println("Vị trí không hợp lệ.");
        }
    }

    private static void xoa() {
        System.out.print("Nhập MSSV cần xóa: ");
        String mssvXoa = sc.nextLine();
        int indexFound = -1;

        for (int i = 0; i < currentSize; i++) {
            if (danhsachMSSV[i].equals(mssvXoa)) {
                indexFound = i;
                break;
            }
        }

        if (indexFound != -1) {
            for (int i = indexFound; i < currentSize - 1; i++) {
                danhsachMSSV[i] = danhsachMSSV[i + 1];
            }
            currentSize--;
            System.out.println("Đã xóa thành công.");
        } else {
            System.out.println("Không tìm thấy.");
        }
    }

    private static void timKiem() {
        System.out.print("Nhập từ khóa: ");
        String key = sc.nextLine().toLowerCase();
        for (int i = 0; i < currentSize; i++) {
            if (danhsachMSSV[i].toLowerCase().contains(key)) {
                System.out.printf("Tìm thấy: %s", danhsachMSSV[i]);
            }
        }
    }
}