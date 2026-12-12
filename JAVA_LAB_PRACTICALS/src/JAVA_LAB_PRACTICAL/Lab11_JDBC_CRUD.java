
package JAVA_LAB_PRACTICAL;

import java.sql.*;
import java.util.Scanner;

public class Lab11_JDBC_CRUD {

    static final String URL =
            "jdbc:mysql://localhost:3306/java_lab";

    static final String USER = "root";
    static final String PASSWORD = "Mansha$1909";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try (
            Connection con = DriverManager.getConnection(
                    URL, USER, PASSWORD
            )
        ) {

            int choice;

            do {

                System.out.println("\n===== STUDENT CRUD APPLICATION =====");
                System.out.println("1. Insert Student");
                System.out.println("2. Display Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                Statement stmt = con.createStatement();

                switch (choice) {

                    // INSERT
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
                            "INSERT INTO Student VALUES (" +
                            id + ", '" + name + "', '" +
                            course + "', " + marks + ")";

                        stmt.executeUpdate(insertQuery);

                        System.out.println("Student inserted successfully!");
                        break;

                    // DISPLAY
                    case 2:

                        ResultSet rs = stmt.executeQuery(
                                "SELECT * FROM Student"
                        );

                        System.out.println("\nID  NAME  COURSE  MARKS");

                        while (rs.next()) {

                            System.out.println(
                                rs.getInt("id") + "  " +
                                rs.getString("name") + "  " +
                                rs.getString("course") + "  " +
                                rs.getDouble("marks")
                            );
                        }

                        rs.close();
                        break;

                    // UPDATE
                    case 3:

                        System.out.print("Enter Student ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter New Marks: ");
                        marks = sc.nextDouble();

                        String updateQuery =
                            "UPDATE Student SET marks = " +
                            marks + " WHERE id = " + id;

                        int updated = stmt.executeUpdate(updateQuery);

                        if (updated > 0) {
                            System.out.println("Student updated successfully!");
                        } else {
                            System.out.println("Student not found!");
                        }

                        break;

                    // DELETE
                    case 4:

                        System.out.print("Enter Student ID: ");
                        id = sc.nextInt();

                        String deleteQuery =
                            "DELETE FROM Student WHERE id = " + id;

                        int deleted = stmt.executeUpdate(deleteQuery);

                        if (deleted > 0) {
                            System.out.println("Student deleted successfully!");
                        } else {
                            System.out.println("Student not found!");
                        }

                        break;

                    case 5:

                        System.out.println("Exiting application...");
                        break;

                    default:

                        System.out.println("Invalid choice!");
                }

                stmt.close();

            } while (choice != 5);

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
