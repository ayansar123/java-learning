import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertStudent {
    public static void main(String[] args) {
        String sql = "INSERT INTO students (name, marks) VALUES (?, ?)";

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Ayan");
            ps.setInt(2, 85);
            int rows = ps.executeUpdate();
            System.out.println(rows + " row inserted");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}