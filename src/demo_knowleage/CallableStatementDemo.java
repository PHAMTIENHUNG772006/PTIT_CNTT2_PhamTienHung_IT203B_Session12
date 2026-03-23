package demo_knowleage;

import java.sql.*;

public class CallableStatementDemo {
    public static void main(String[] args) throws SQLException {
        try (
                Connection connection = DB_Connection.openConnection();
        ) {
            CallableStatement call = connection.prepareCall("{call get_all_student()}");

            ResultSet rs = call.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getInt("id"));
                System.out.println(rs.getString("name"));
                System.out.println(rs.getInt("age"));
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
}
