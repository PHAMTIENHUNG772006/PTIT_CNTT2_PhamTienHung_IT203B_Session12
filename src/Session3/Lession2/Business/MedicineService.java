package Session3.Lession2.Business;

import java.sql.*;
import java.time.LocalDate;

public class MedicineService {
    private Connection conn;

    public MedicineService(Connection conn) {
        this.conn = conn;
    }

    public void updateMedicineStock(int id, int addedQuantity) throws SQLException {
        String sql = "UPDATE medicines SET stock = stock + ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, addedQuantity);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void findMedicinesByPriceRange(double minPrice, double maxPrice) throws SQLException {
        String sql = "SELECT * FROM medicines WHERE price BETWEEN ? AND ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, minPrice);
            ps.setDouble(2, maxPrice);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " +
                        rs.getString("name") + " - " +
                        rs.getDouble("price"));
            }
        }
    }

    public void calculatePrescriptionTotal(int prescriptionId) throws SQLException {
        String sql = "{CALL CalculatePrescriptionTotal(?, ?)}";
        try (CallableStatement cs = conn.prepareCall(sql)) {
            cs.setInt(1, prescriptionId);
            cs.registerOutParameter(2, Types.DECIMAL);
            cs.execute();
            System.out.println("Tổng tiền đơn thuốc: " + cs.getBigDecimal(2));
        }
    }

    public void getDailyRevenue(LocalDate date) throws SQLException {
        String sql = "{CALL GetDailyRevenue(?, ?)}";
        try (CallableStatement cs = conn.prepareCall(sql)) {
            cs.setDate(1, java.sql.Date.valueOf(date));
            cs.registerOutParameter(2, Types.DECIMAL);
            cs.execute();
            System.out.println("Doanh thu ngày " + date + ": " + cs.getBigDecimal(2));
        }
    }


}
