package Session1.Lession1;

import demo_knowleage.DB_Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PrepareStatement {
    public static void main(String[] args) {

        /*
        trong trường hợp cũ của Statement thực hiện thao tác truy vấn thì sử dụng nối chuỗi sẽ gây một lỗ hổng về bảo mật
        vì nếu điều kiện bị sửa đổi thêm " or 1 = "1" luôn true thì mọi dữ liệu sẽ được lấy ra nên ta nên xử dụng PrepareStatement để sử lý các tham số để so sánh trong mệnh đề where
        trong đó cơ chế pre_compiled sẽ không chèn trực tiếp dữ liệu mà chỉ truyền kiểu dữ liệu được truyền vao trong câu truy vấn
        giúp không cần khởi tạo lại nhiều lần mà chỉ việc thay dối số vào và thực hiện
         */
        try (
                Connection con = DB_Connection.openConnection();

                PreparedStatement pre = con.prepareStatement("select * from Doctors where code = ? and pass = ?");
        ) {
            pre.setNString(1,"code");
            pre.setNString(2,"passwword");

            ResultSet resultSet = pre.executeQuery();




        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
