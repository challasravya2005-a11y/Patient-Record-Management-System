import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PatientDAO {

    public void addPatient(Patient patient) {
        String sql = "INSERT INTO patients "
                + "(patient_id, name, age, gender, disease) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patient.getPatientId());
            ps.setString(2, patient.getName());
            ps.setInt(3, patient.getAge());
            ps.setString(4, patient.getGender());
            ps.setString(5, patient.getDisease());

            int rows = ps.executeUpdate();
            System.out.println(rows + " patient record added.");

        } catch (SQLException e) {
            System.out.println("Could not add patient: " + e.getMessage());
        }
    }

    public void viewPatients() {
        String sql = "SELECT * FROM patients";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                found = true;
                printPatient(rs);
            }

            if (!found) {
                System.out.println("No patient records found.");
            }

        } catch (SQLException e) {
            System.out.println("Could not view patients: " + e.getMessage());
        }
    }

    public void searchPatient(int patientId) {
        String sql = "SELECT * FROM patients WHERE patient_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    printPatient(rs);
                } else {
                    System.out.println("Patient not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not search patient: " + e.getMessage());
        }
    }

    public void deletePatient(int patientId) {
        String sql = "DELETE FROM patients WHERE patient_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient record deleted.");
            } else {
                System.out.println("Patient not found.");
            }

        } catch (SQLException e) {
            System.out.println("Could not delete patient: " + e.getMessage());
        }
    }

    private void printPatient(ResultSet rs) throws SQLException {
        System.out.println("------------------------------");
        System.out.println("Patient ID : " + rs.getInt("patient_id"));
        System.out.println("Name       : " + rs.getString("name"));
        System.out.println("Age        : " + rs.getInt("age"));
        System.out.println("Gender     : " + rs.getString("gender"));
        System.out.println("Disease    : " + rs.getString("disease"));
        System.out.println("------------------------------");
    }
}
