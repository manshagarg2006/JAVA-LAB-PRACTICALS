
package JAVA_LAB_PRACTICAL;

import java.sql.*;

public class Lab10_JDBCConnection {

    static final String URL =
            "jdbc:mysql://localhost:3306/java_lab";

    static final String USER = "root";
    static final String PASSWORD = "Mansha$1909";

    public static void main(String[] args) {

        String createTable =
                "CREATE TABLE IF NOT EXISTS Student (" +
                "id INT PRIMARY KEY, " +
                "name VARCHAR(50), " +
                "course VARCHAR(50), " +
                "marks DOUBLE)";

        try (
            Connection con =
                DriverManager.getConnection(URL, USER, PASSWORD);

            Statement stmt = con.createStatement()
        ) {

            System.out.println("Database connected successfully!");

            stmt.executeUpdate(createTable);

            System.out.println("Table created successfully!");

            String insert =
                    "INSERT INTO Student VALUES " +
                    "(1, 'Mansha', 'CSE', 92.5)";

            stmt.executeUpdate(insert);

            System.out.println("Record inserted successfully!");

            String query = "SELECT * FROM Student";

            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\nStudent Records:");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getString("course") + " " +
                    rs.getDouble("marks")
                );
            }

            rs.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
