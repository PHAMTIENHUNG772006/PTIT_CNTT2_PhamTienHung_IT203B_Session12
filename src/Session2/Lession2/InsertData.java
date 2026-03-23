package Session2.Lession2;

import demo_knowleage.DB_Connection;
import Session2.Lession2.TestResult;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

public class InsertData {
    public static void main(String[] args) {
        List<TestResult> list = Arrays.asList(
                new TestResult("Test 1"),
                new TestResult("Test 2"),
                new TestResult("Test 3")
        );

        try (Connection con = DB_Connection.openConnection();
             PreparedStatement pre = con.prepareStatement("insert into Results(data) values (?)")) {

            for (TestResult tr : list) {
                pre.setString(1, tr.getData());
                pre.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}