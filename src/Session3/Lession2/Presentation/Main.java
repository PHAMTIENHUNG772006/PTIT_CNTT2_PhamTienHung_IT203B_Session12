package Session3.Lession2.Presentation;

import Session3.Lession1.Dao.DB_Connection;
import Session3.Lession2.Business.MedicineService;

import java.sql.Connection;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        try (Connection conn = DB_Connection.openConnection()) {

            MedicineService service = new MedicineService(conn);

            service.updateMedicineStock(1, 50);


            service.findMedicinesByPriceRange(10.0, 100.0);


            service.calculatePrescriptionTotal(1);

            service.getDailyRevenue(LocalDate.of(2026, 3, 23));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
