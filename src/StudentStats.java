import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentStats {
    public static void main(String[] args) {
        String sql = "SELECT COUNT(*) AS total, AVG(marks) AS average, "
                + "MAX(marks) AS top FROM students";

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("Students = " + rs.getInt("total"));
                System.out.printf("Average = %.2f%n", rs.getDouble("average"));
                System.out.println("Highest = " + rs.getInt("top"));
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}