package Session1.Lession2;

import demo_knowleage.DB_Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Statement {
    public static void main(String[] args) {
        /*
        Tại vì trong trường hợp này thì khi ta sử dụng các phương thức như setDouble(), setInt() chỉ nhầm mục đích gán cho kiểu dữ liệu được truyền vào trong câu truy vấn mà không
        truyền thảng trực tiếp dữ liệu vào trong sẽ không bị dính lỗi SQL Injection do ta sử dụng nối chuỗi
        ? dấu hỏi chấm chỉ đại diện là 1 tham số sẽ được truyền vào
         */
        try (
                Connection con = DB_Connection.openConnection();

                PreparedStatement pre = con.prepareStatement("update vitals set tempurature = ? where p_id = ?");
        ) {
            pre.setDouble(1,37.5);
            pre.setNString(2,"patientId");

            int rowsAffected = pre.executeUpdate();
            System.out.println("Số phần tử bị thay đổi: " + rowsAffected);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
