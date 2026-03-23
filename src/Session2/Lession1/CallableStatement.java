package Session2.Lession1;

import demo_knowleage.DB_Connection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class CallableStatement {
    public static void main(String[] args) {
        /*
        vì khi dùng registerOutParameter là ta đang thực hiện đk tham số out để ta có thể nhận ra ngoài
        ở đây là total_cost , nếu trong sql đầu vào là decima thì đăng kí bằng Types.DECIMAL
         */
        try (
                Connection con = DB_Connection.openConnection();

                java.sql.CallableStatement cs = con.prepareCall("{call get_drug_statistics(?,?)}");
        ) {
            cs.setInt(1, 001);

            cs.registerOutParameter(2, Types.DECIMAL);

            cs.execute();

            java.math.BigDecimal cost = cs.getBigDecimal(2);

            System.out.println("Chi phí phẫu thuật của bệnh nhân 001 là: " + cost);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
