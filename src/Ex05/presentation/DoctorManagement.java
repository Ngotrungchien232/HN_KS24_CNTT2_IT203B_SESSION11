package Ex05.presentation;



import Ex05.business.DoctorBusiness;
import Ex05.model.Doctor;
import java.util.Scanner;

public class DoctorManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DoctorBusiness business = new DoctorBusiness();
        int choice = 0;

        while (true) {
            System.out.println("\n=== HỆ THỐNG QUẢN LÝ BỆNH VIỆN RIKKEI-CARE ===");
            System.out.println("1. Xem danh sách bác sĩ");
            System.out.println("2. Thêm bác sĩ mới");
            System.out.println("3. Thống kê bác sĩ theo chuyên khoa");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng (1-4): ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" Lỗi: Vui lòng nhập số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1:
                    business.displayDoctors();
                    break;
                case 2:
                    System.out.print("Nhập mã bác sĩ: ");
                    String id = scanner.nextLine();
                    System.out.print("Nhập họ tên: ");
                    String name = scanner.nextLine();
                    System.out.print("Nhập chuyên khoa: ");
                    String spec = scanner.nextLine();

                    Doctor newDoc = new Doctor(id, name, spec);
                    business.addNewDoctor(newDoc);
                    break;
                case 3:
                    business.displayStats();
                    break;
                case 4:
                    System.out.println(" Đã thoát chương trình. Tạm biệt!");
                    scanner.close();
                    return;
                default:
                    System.out.println(" Vui lòng chọn từ 1 đến 4!");
            }
        }
    }
}
