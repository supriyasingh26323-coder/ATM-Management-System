import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/atm_system",
                    "root",
                    "");

            System.out.print("Enter User ID: ");
            int id = sc.nextInt();

            System.out.print("Enter PIN: ");
            String pin = sc.next();

            String query = "SELECT * FROM users WHERE id=? AND pin=?";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, id);
            pst.setString(2, pin);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                String name = rs.getString("name");
                double balance = rs.getDouble("balance");

                System.out.println("\nWelcome " + name);

                while (true) {

                    System.out.println("\n1. Check Balance");
                    System.out.println("2. Deposit");
                    System.out.println("3. Withdraw");
                    System.out.println("4. Change PIN");
                    System.out.println("5. Exit");

                    System.out.print("Choose Option: ");
                    int choice = sc.nextInt();

                    if (choice == 1) {

                        System.out.println("Balance: ₹" + balance);

                    } else if (choice == 2) {

                        System.out.print("Enter Amount: ");
                        double deposit = sc.nextDouble();

                        balance += deposit;

                        PreparedStatement update = con.prepareStatement(
                                "UPDATE users SET balance=? WHERE id=?");

                        update.setDouble(1, balance);
                        update.setInt(2, id);

                        update.executeUpdate();

                        System.out.println("Money Deposited Successfully");

                    } else if (choice == 3) {

                        System.out.print("Enter Amount: ");
                        double withdraw = sc.nextDouble();

                        if (withdraw <= balance) {

                            balance -= withdraw;

                            PreparedStatement update = con.prepareStatement(
                                    "UPDATE users SET balance=? WHERE id=?");

                            update.setDouble(1, balance);
                            update.setInt(2, id);

                            update.executeUpdate();

                            System.out.println("Money Withdrawn Successfully");

                        } else {

                            System.out.println("Insufficient Balance");
                        }

                    } else if (choice == 4) {

                        System.out.print("Enter New PIN: ");
                        String newPin = sc.next();

                        PreparedStatement pinUpdate = con.prepareStatement(
                                "UPDATE users SET pin=? WHERE id=?");

                        pinUpdate.setString(1, newPin);
                        pinUpdate.setInt(2, id);

                        pinUpdate.executeUpdate();

                        System.out.println("PIN Changed Successfully");

                    } else if (choice == 5) {

                        System.out.println("Thank You");
                        break;

                    } else {

                        System.out.println("Invalid Choice");
                    }
                }

            } else {

                System.out.println("Wrong ID or PIN");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}