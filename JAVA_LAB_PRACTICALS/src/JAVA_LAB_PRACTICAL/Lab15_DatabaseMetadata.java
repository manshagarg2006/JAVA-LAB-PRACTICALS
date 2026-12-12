
package JAVA_LAB_PRACTICAL;

import java.sql.*;

public class Lab15_DatabaseMetadata {

    static final String URL =
            "jdbc:mysql://localhost:3306/java_lab";

    static final String USER = "root";
    static final String PASSWORD = "Mansha$1909";

    public static void main(String[] args) {

        try (
            Connection con = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(
                    "SELECT * FROM Student"
            )
        ) {

            // RESULT SET METADATA
            ResultSetMetaData rsmd = rs.getMetaData();

            int columns = rsmd.getColumnCount();

            System.out.println("===== RESULT SET METADATA =====");

            System.out.println("Total Columns: " + columns);

            for (int i = 1; i <= columns; i++) {

                System.out.println("\nColumn Number: " + i);

                System.out.println("Column Name: "
                        + rsmd.getColumnName(i));

                System.out.println("Column Type: "
                        + rsmd.getColumnTypeName(i));

                System.out.println("Column Size: "
                        + rsmd.getColumnDisplaySize(i));
            }

            // DATABASE METADATA
            DatabaseMetaData dbmd = con.getMetaData();

            System.out.println("\n===== DATABASE METADATA =====");

            System.out.println("Database Name: "
                    + dbmd.getDatabaseProductName());

            System.out.println("Database Version: "
                    + dbmd.getDatabaseProductVersion());

            System.out.println("Driver Name: "
                    + dbmd.getDriverName());

            System.out.println("Driver Version: "
                    + dbmd.getDriverVersion());

            System.out.println("Username: "
                    + dbmd.getUserName());

            // TABLE INFORMATION
            System.out.println("\n===== TABLE INFORMATION =====");

            try (
                ResultSet tables = dbmd.getTables(
                        con.getCatalog(),
                        null,
                        "%",
                        new String[]{"TABLE"}
                )
            ) {

                while (tables.next()) {

                    System.out.println(
                            "Table Name: "
                            + tables.getString("TABLE_NAME")
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
