
package JAVA_LAB_PRACTICAL;

import java.sql.*;
import java.util.Scanner;

public class Lab12_PreparedStatement {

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

                System.out.println("\n===== PREPARED STATEMENT =====");
                System.out.println("1. Insert Student");
                System.out.println("2. Search Student");
                System.out.println("3. Update Student");
                System.out.println("4. Display All Students");
                System.out.println("5. Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    // INSERT STUDENT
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

                        PreparedStatement ps1 =
                            con.prepareStatement(insertQuery);

                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.setString(3, course);
                        ps1.setDouble(4, marks);

                        ps1.executeUpdate();

                        System.out.println("Student inserted successfully!");

                        ps1.close();
                        break;

                    // SEARCH STUDENT
                    case 2:

                        System.out.print("Enter Student ID: ");
                        id = sc.nextInt();

                        String searchQuery =
                            "SELECT * FROM Student WHERE id = ?";

                        PreparedStatement ps2 =
                            con.prepareStatement(searchQuery);

                        ps2.setInt(1, id);

                        ResultSet rs = ps2.executeQuery();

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

                        rs.close();
                        ps2.close();
                        break;

                    // UPDATE STUDENT
                    case 3:

                        System.out.print("Enter Student ID: ");
                        id = sc.nextInt();

                        System.out.print("Enter New Marks: ");
                        marks = sc.nextDouble();

                        String updateQuery =
                            "UPDATE Student SET marks = ? WHERE id = ?";

                        PreparedStatement ps3 =
                            con.prepareStatement(updateQuery);

                        ps3.setDouble(1, marks);
                        ps3.setInt(2, id);

                        int updated = ps3.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Student updated successfully!");
                        } else {
                            System.out.println("Student not found!");
                        }

                        ps3.close();
                        break;

                    // DISPLAY ALL STUDENTS
                    case 4:

                        String displayQuery =
                            "SELECT * FROM Student";

                        PreparedStatement ps4 =
                            con.prepareStatement(displayQuery);

                        ResultSet rs2 = ps4.executeQuery();

                        System.out.println("\nID  NAME  COURSE  MARKS");

                        while (rs2.next()) {

                            System.out.println(
                                rs2.getInt("id") + "  " +
                                rs2.getString("name") + "  " +
                                rs2.getString("course") + "  " +
                                rs2.getDouble("marks")
                            );
                        }

                        rs2.close();
                        ps4.close();
                        break;

                    case 5:

                        System.out.println("Exiting...");
                        break;

                    default:

                        System.out.println("Invalid choice!");
                }

            } while (choice != 5);

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
