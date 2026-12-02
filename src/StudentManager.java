import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentManager {

    static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number");
            }
        }
    }

    // 1. Add student
    static void addStudent(Scanner sc) {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();

        int marks = readInt(sc, "Marks (0-100): ");

        if (name.isEmpty() || marks < 0 || marks > 100) {
            System.out.println("Invalid name or marks");
            return;
        }

        String sql =
                "INSERT INTO students (name, marks) VALUES (?, ?)";

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, marks);

            ps.executeUpdate();

            System.out.println("Student added");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. View all students
    static void viewAll() {
        String sql =
                "SELECT id, name, marks FROM students ORDER BY id";

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean any = false;

            while (rs.next()) {
                any = true;

                System.out.println(
                        rs.getInt("id") + " | "
                                + rs.getString("name") + " | "
                                + rs.getInt("marks")
                );
            }

            if (!any) {
                System.out.println("No students yet");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 3. Update student marks
    static void updateMarks(Scanner sc) {
        int id = readInt(sc, "Student id: ");

        int marks = readInt(sc, "New marks (0-100): ");

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100");
            return;
        }

        String sql =
                "UPDATE students SET marks = ? WHERE id = ?";

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, marks);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            System.out.println(
                    rows > 0
                            ? "Marks updated"
                            : "No student with id " + id
            );

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 4. Delete student
    static void deleteStudent(Scanner sc) {
        int id = readInt(sc, "Student id to delete: ");

        String sql =
                "DELETE FROM students WHERE id = ?";

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println(
                    rows > 0
                            ? "Deleted"
                            : "No student with id " + id
            );

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 5. Display statistics
    static void showStats() {
        String sql =
                "SELECT COUNT(*) AS total, "
                        + "AVG(marks) AS average, "
                        + "MAX(marks) AS top "
                        + "FROM students";

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                int total = rs.getInt("total");

                System.out.println("Students = " + total);

                if (total > 0) {
                    System.out.printf(
                            "Average = %.2f%n",
                            rs.getDouble("average")
                    );

                    System.out.println(
                            "Highest = " + rs.getInt("top")
                    );
                } else {
                    System.out.println("Average = N/A");
                    System.out.println("Highest = N/A");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Main menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("1. Add student");
            System.out.println("2. View all");
            System.out.println("3. Update marks");
            System.out.println("4. Delete student");
            System.out.println("5. Stats");
            System.out.println("0. Exit");

            int choice = readInt(sc, "Choose: ");

            if (choice == 1) {
                addStudent(sc);

            } else if (choice == 2) {
                viewAll();

            } else if (choice == 3) {
                updateMarks(sc);

            } else if (choice == 4) {
                deleteStudent(sc);

            } else if (choice == 5) {
                showStats();

            } else if (choice == 0) {
                System.out.println("Bye");
                break;

            } else {
                System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}