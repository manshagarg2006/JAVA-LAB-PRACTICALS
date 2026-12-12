
package JAVA_LAB_PRACTICAL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.Scanner;

public class Lab16_TransactionManagement {

    static final String URL =
            "jdbc:mysql://localhost:3306/java_lab";

    static final String USER = "root";
    static final String PASSWORD = "Mansha$1909";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Sender Account ID: ");
        int senderId = sc.nextInt();

        System.out.print("Enter Receiver Account ID: ");
        int receiverId = sc.nextInt();

        System.out.print("Enter Amount to Transfer: ");
        BigDecimal amount = sc.nextBigDecimal();

        if (senderId == receiverId) {
            System.out.println("Sender and receiver cannot be the same.");
            sc.close();
            return;
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Amount must be greater than zero.");
            sc.close();
            return;
        }

        try (Connection con =
                DriverManager.getConnection(URL, USER, PASSWORD)) {

            // Disable automatic commit
            con.setAutoCommit(false);

            try {
                // Debit money from sender
                String debitQuery =
                    "UPDATE BankAccount " +
                    "SET balance = balance - ? " +
                    "WHERE account_id = ? AND balance >= ?";

                try (PreparedStatement debit =
                        con.prepareStatement(debitQuery)) {

                    debit.setBigDecimal(1, amount);
                    debit.setInt(2, senderId);
                    debit.setBigDecimal(3, amount);

                    int rows = debit.executeUpdate();

                    if (rows != 1) {
                        throw new SQLException(
                            "Sender account not found or insufficient balance.");
                    }
                }

                // Credit money to receiver
                String creditQuery =
                    "UPDATE BankAccount " +
                    "SET balance = balance + ? " +
                    "WHERE account_id = ?";

                try (PreparedStatement credit =
                        con.prepareStatement(creditQuery)) {

                    credit.setBigDecimal(1, amount);
                    credit.setInt(2, receiverId);

                    int rows = credit.executeUpdate();

                    if (rows != 1) {
                        throw new SQLException(
                            "Receiver account not found.");
                    }
                }

                // Save both changes permanently
                con.commit();

                System.out.println("\nTransaction Successful!");
                System.out.println("Amount Transferred: " + amount);

            } catch (SQLException e) {

                // Undo changes if anything goes wrong
                try {
                    con.rollback();
                    System.out.println("\nTransaction Failed!");
                    System.out.println("All changes rolled back.");
                } catch (SQLException rollbackError) {
                    System.out.println("Rollback failed: "
                            + rollbackError.getMessage());
                }

                System.out.println("Error: " + e.getMessage());
                System.out.println("SQL State: " + e.getSQLState());
                System.out.println("Error Code: " + e.getErrorCode());
            }

        } catch (SQLException e) {
            System.out.println("Database Connection Error: "
                    + e.getMessage());
        }

        sc.close();
    }
}
