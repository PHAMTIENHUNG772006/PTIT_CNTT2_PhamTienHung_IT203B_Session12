package Session3.Lession1.Business;

import Session3.Lession1.Model.Patient;
import demo_knowleage.DB_Connection;

import java.sql.*;

public class HopitalServiceImpl implements HospitalService{

    @Override
    public boolean addPatient(Patient patient) {
        String sql = "insert into patients (patient_name, age, treatmentDepartment) values (?, ?, ?)";
        try (
                Connection connection = DB_Connection.openConnection();
                PreparedStatement pre = connection.prepareStatement(sql);
        ) {
            pre.setString(1, patient.getName());
            pre.setInt(2, patient.getAge());
            pre.setString(3, patient.getDepartment());

            int rowsAffected = pre.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    @Override
    public boolean updatePatient(int id ,Patient patient) {
        String sql = "update patients set patient_name = ?, age = ?, treatmentDepartment = ? where patient_id = ?";
        try (
                Connection connection = DB_Connection.openConnection();
                PreparedStatement pre = connection.prepareStatement(sql);
        ) {
            pre.setString(1, patient.getName());
            pre.setInt(2, patient.getAge());
            pre.setString(3, patient.getDepartment());
            pre.setInt(4, id);

            int rowsAffected = pre.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void Discharged() {
        try (
                Connection connection = DB_Connection.openConnection();
                CallableStatement cs = connection.prepareCall("{call CALCULATE_DISCHARGE_FEE(?,?)}");
        ) {
            cs.setInt(1, 3);

            cs.registerOutParameter(2, Types.DECIMAL);

            cs.execute();

            java.math.BigDecimal cost = cs.getBigDecimal(2);

            System.out.println("Tổng viện phí 3 ngày là : " + cost);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void displayAll() {
        String sql = "SELECT patient_id, patient_name, age, treatmentDepartment FROM Patients";
        try (
                Connection connection = DB_Connection.openConnection();
                PreparedStatement pre = connection.prepareStatement(sql);
                ResultSet rs = pre.executeQuery();
        ) {
            System.out.println("Danh sách bệnh nhân :");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("patient_id"));
                System.out.println("Name: " + rs.getString("patient_name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Department: " + rs.getString("treatmentDepartment"));
                System.out.println("-------------------------");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
