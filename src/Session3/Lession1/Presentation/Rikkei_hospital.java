package Session3.Lession1.Presentation;

import Session3.Lession1.Business.HopitalServiceImpl;
import Session3.Lession1.Business.HospitalService;
import Session3.Lession1.Dao.DB_Connection;
import Session3.Lession1.Model.Patient;

import java.sql.Connection;
import java.util.Scanner;

public class Rikkei_hospital {
    public static void main(String[] args) {
        HopitalServiceImpl service = new HopitalServiceImpl();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU QUẢN LÝ BỆNH NHÂN =====");
            System.out.println("1. Danh sách bệnh nhân");
            System.out.println("2. Tiếp nhận bệnh nhân mới");
            System.out.println("3. Cập nhật bệnh án");
            System.out.println("4. Xuất viện & Tính phí");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    service.displayAll();
                    break;
                case 2:
                   Patient newPatient = new Patient();

                   newPatient.InputData();

                    if (service.addPatient(newPatient)) {
                        System.out.println("Thêm bệnh nhân thành công!");
                    } else {
                        System.out.println("Thêm bệnh nhân thất bại!");
                    }
                    break;
                case 3:
                    System.out.print("Nhập ID bệnh nhân cần cập nhật: ");
                    int updateId = Integer.parseInt(sc.nextLine());
                    Patient updatePatient = new Patient();
                    updatePatient.InputData();
                    if (service.updatePatient(updateId, updatePatient)) {
                        System.out.println("Cập nhật thành công!");
                    } else {
                        System.out.println("Cập nhật thất bại!");
                    }
                    break;
                case 4:
                    service.Discharged();
                    break;
                case 5:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 5);
    }
}