package demo_knowleage;

import java.sql.Connection;

import java.sql.ResultSet;
import java.sql.SQLException;
import  java.sql.PreparedStatement;

public class PrepareStatementDemo {
    public static void main(String[] args) throws SQLException {

        try (
                Connection connection = DB_Connection.openConnection();
        PreparedStatement pre = connection.prepareStatement("select * from student where id = ?");
        ){
            // truyền tham số nếu có
            pre.setInt(1,2); // tìm id = 2
            //thực thi câu lệnh
            ResultSet resultSet = pre.executeQuery();
            // sử lý kết quả
            if (resultSet.next()){
                String name = resultSet.getString(2);
                System.out.println(name);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
