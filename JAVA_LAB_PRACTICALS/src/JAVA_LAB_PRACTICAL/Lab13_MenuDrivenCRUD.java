
package JAVA_LAB_PRACTICAL;

import java.sql.*;
import java.util.Scanner;

public class Lab13_MenuDrivenCRUD {

    static final String URL =
            "jdbc:mysql://localhost:3306/java_lab";

    static final String USER = "root";
    static final String PASSWORD = "Mansha$1909";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try (Connection con =
                DriverManager.getConnection(URL, USER, PASSWORD)) {

            int choice;

            do {

                System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. Display All Students");
                System.out.println("3. Search Student by ID");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    // ADD STUDENT
                    case 1:

                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        String insertQuery =
                                "INSERT INTO Student VALUES (?, ?, ?, ?)";

                        try (PreparedStatement ps =
                                con.prepareStatement(insertQuery)) {

                            ps.setInt(1, id);
                            ps.setString(2, name);
                            ps.setString(3, course);
                            ps.setDouble(4, marks);

                            ps.executeUpdate();

                            System.out.println("Student added successfully!");
                        }

                        break;

                    // DISPLAY ALL STUDENTS
                    case 2:

                        String selectQuery =
                                "SELECT * FROM Student";

                        try (PreparedStatement ps =
                                con.prepareStatement(selectQuery);
                             ResultSet rs = ps.executeQuery()) {

                            System.out.println("\nID\tNAME\tCOURSE\tMARKS");

                            while (rs.next()) {

                                System.out.println(
                                    rs.getInt("id") + "\t" +
                                    rs.getString("name") + "\t" +
                                    rs.getString("course") + "\t" +
                                    rs.getDouble("marks")
                                );
                            }
                        }

                        break;

                    // SEARCH STUDENT
                    case 3:

                        System.out.print("Enter Student ID: ");
                        id = sc.nextInt();

                        String searchQuery =
                                "SELECT * FROM Student WHERE id = ?";

                        try (PreparedStatement ps =
                                con.prepareStatement(searchQuery)) {

                            ps.setInt(1, id);

                            try (ResultSet rs = ps.executeQuery()) {

                                if (rs.next()) {

                                    System.out.println("\nStudent Found!");
                                    System.out.println("ID: " +
                                            rs.getInt("id"));

                                    System.out.println("Name: " +
                                            rs.getString("name"));

                                    System.out.println("Course: " +
                                            rs.getString("course"));

                                    System.out.println("Marks: " +
                                            rs.getDouble("marks"));

                                } else {

                                    System.out.println("Student not found!");
                                }
                            }
                        }

                        break;

                    // UPDATE STUDENT
                    case 4:

                        System.out.print("Enter Student ID: ");
                        id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        name = sc.nextLine();

                        System.out.print("Enter New Course: ");
                        course = sc.nextLine();

                        System.out.print("Enter New Marks: ");
                        marks = sc.nextDouble();

                        String updateQuery =
                                "UPDATE Student SET name = ?, " +
                                "course = ?, marks = ? WHERE id = ?";

                        try (PreparedStatement ps =
                                con.prepareStatement(updateQuery)) {

                            ps.setString(1, name);
                            ps.setString(2, course);
                            ps.setDouble(3, marks);
                            ps.setInt(4, id);

                            int updated = ps.executeUpdate();

                            if (updated > 0) {
                                System.out.println("Student updated successfully!");
                            } else {
                                System.out.println("Student not found!");
                            }
                        }

                        break;

                    // DELETE STUDENT
                    case 5:

                        System.out.print("Enter Student ID: ");
                        id = sc.nextInt();

                        String deleteQuery =
                                "DELETE FROM Student WHERE id = ?";

                        try (PreparedStatement ps =
                                con.prepareStatement(deleteQuery)) {

                            ps.setInt(1, id);

                            int deleted = ps.executeUpdate();

                            if (deleted > 0) {
                                System.out.println("Student deleted successfully!");
                            } else {
                                System.out.println("Student not found!");
                            }
                        }

                        break;

                    case 6:

                        System.out.println("Exiting Student Management System...");
                        break;

                    default:

                        System.out.println("Invalid choice! Try again.");
                }

            } while (choice != 6);

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
