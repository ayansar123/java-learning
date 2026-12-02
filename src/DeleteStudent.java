import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteStudent {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Student ID to delete");
    int id = Integer.parseInt(sc.nextLine());

    String sql = "DELETE FROM students WHERE id = ?";

    try (Connection conn = DriverManager.getConnection("jdbc:sqlite:students.db");
        PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, id);
        int rows = ps.executeUpdate();
        System.out.println("Deleted " + "No student id " + id);

    } catch (SQLException e) {
    System.out.println("Error: " + e.getMessage());
    }
    }

}
