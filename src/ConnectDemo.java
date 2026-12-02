import javax.swing.plaf.PanelUI;
import java.sql.Connection;
import java.sql.SQLException;

public class ConnectDemo {
    public static void main(String[] args) {
    try (Connection con = Db.getConnection()) {
     System.out.println("Connected to MySQL");
    } catch (SQLException e) {
        System.out.println("Connection Failed" + e.getMessage());
    }
    }
}
