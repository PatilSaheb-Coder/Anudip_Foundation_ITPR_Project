import java.sql.*;
import java.util.Scanner;

public class BankAccountManagement {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/bankdb";
        String user = "root";   // Your MySQL username
        String pass = "12345";  // Your MySQL password

        Scanner sc = new Scanner(System.in);

        try {
            // 1. Load and register driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish connection
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("Connected to Bank Database Successfully!");

            while (true) {
                System.out.println("\n=== BANK ACCOUNT MANAGEMENT SYSTEM ===");
                System.out.println("1. Create Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Update Account Balance");
                System.out.println("4. Close Account");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    // CREATE ACCOUNT
                    case 1:
                        System.out.print("Enter Account Number: ");
                        int accNo = sc.nextInt();
                        sc.nextLine(); // consume newline
                        System.out.print("Enter Account Holder Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Initial Balance: ");
                        double balance = sc.nextDouble();

                        String insertQuery = "INSERT INTO account VALUES (?, ?, ?)";
                        PreparedStatement psInsert = con.prepareStatement(insertQuery);
                        psInsert.setInt(1, accNo);
                        psInsert.setString(2, name);
                        psInsert.setDouble(3, balance);

                        int rowsInserted = psInsert.executeUpdate();
                        System.out.println(rowsInserted + " account created successfully!");
                        psInsert.close();
                        break;

                    // DISPLAY ALL ACCOUNTS
                    case 2:
                        String selectQuery = "SELECT * FROM account";
                        Statement stmt = con.createStatement();
                        ResultSet rs = stmt.executeQuery(selectQuery);

                        System.out.println("\nAccount_No\tName\t\tBalance");
                        System.out.println("-----------------------------------------");
                        while (rs.next()) {
                            System.out.println(rs.getInt("acc_no") + "\t\t" + rs.getString("name") + "\t\t" + rs.getDouble("balance"));
                        }
                        rs.close();
                        stmt.close();
                        break;

                    // UPDATE BALANCE
                    case 3:
                        System.out.print("Enter Account Number to Update: ");
                        int uAccNo = sc.nextInt();
                        System.out.print("Enter New Balance: ");
                        double newBalance = sc.nextDouble();

                        String updateQuery = "UPDATE account SET balance=? WHERE acc_no=?";
                        PreparedStatement psUpdate = con.prepareStatement(updateQuery);
                        psUpdate.setDouble(1, newBalance);
                        psUpdate.setInt(2, uAccNo);

                        int rowsUpdated = psUpdate.executeUpdate();
                        System.out.println(rowsUpdated + " account updated successfully!");
                        psUpdate.close();
                        break;

                    // DELETE ACCOUNT
                    case 4:
                        System.out.print("Enter Account Number to Delete: ");
                        int dAccNo = sc.nextInt();

                        String deleteQuery = "DELETE FROM account WHERE acc_no=?";
                        PreparedStatement psDelete = con.prepareStatement(deleteQuery);
                        psDelete.setInt(1, dAccNo);

                        int rowsDeleted = psDelete.executeUpdate();
                        System.out.println(rowsDeleted + " account deleted successfully!");
                        psDelete.close();
                        break;

                    // EXIT
                    case 5:
                        System.out.println("Exiting System... Goodbye!");
                        con.close();
                        sc.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice! Try again.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
