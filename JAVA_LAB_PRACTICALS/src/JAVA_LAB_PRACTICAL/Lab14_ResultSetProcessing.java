
package JAVA_LAB_PRACTICAL;

import java.sql.*;
import java.util.ArrayList;

// Student class
class StudentRecord {

    int id;
    String name;
    String course;
    double marks;

    // Constructor
    StudentRecord(int id, String name,
                  String course, double marks) {

        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    // Display student details
    public String toString() {

        return "ID: " + id +
               ", Name: " + name +
               ", Course: " + course +
               ", Marks: " + marks;
    }
}

public class Lab14_ResultSetProcessing {

    static final String URL =
            "jdbc:mysql://localhost:3306/java_lab";

    static final String USER = "root";
    static final String PASSWORD = "Mansha$1909";

    public static void main(String[] args) {

        // ArrayList to store Student objects
        ArrayList<StudentRecord> students = new ArrayList<>();

        String query = "SELECT * FROM Student";

        try (
            Connection con = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(query)
        ) {

            System.out.println("Fetching Student Records...\n");

            // Process ResultSet
            while (rs.next()) {

                int id = rs.getInt("id");

                String name = rs.getString("name");

                String course = rs.getString("course");

                double marks = rs.getDouble("marks");

                // Create Student object
                StudentRecord student =
                        new StudentRecord(id, name, course, marks);

                // Store object in ArrayList
                students.add(student);
            }

            // Display ArrayList
            System.out.println("===== STUDENT RECORDS =====");

            for (StudentRecord s : students) {

                System.out.println(s);
            }

            System.out.println("\nTotal Students: " + students.size());

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
