package dao.impl;

import dao.AccountDAO;
import util.DBConnection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDAOImpl implements AccountDAO {
    public void accountRegister(String name, String nrc, String phoneNo,
                                String accountNumber) throws SQLException {

        String sql = "INSERT INTO accounts (name, nrc, phone_no, account_number, amount) "
                + "VALUES (?, ?, ?, ?, 0)";

        PreparedStatement ps = DBConnection.con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, nrc);
        ps.setString(3, phoneNo);
        ps.setString(4, accountNumber);
        ps.executeUpdate();
    }

    public void addAmount(String accountNumber, double amount) throws SQLException {

        PreparedStatement check = DBConnection.con.prepareStatement(
                "SELECT amount FROM accounts WHERE account_number = ?");
        check.setString(1, accountNumber);
        ResultSet rs = check.executeQuery();
        if (!rs.next())
            throw new SQLException("Account not found!");

        PreparedStatement ps = DBConnection.con.prepareStatement(
                "UPDATE accounts SET amount = amount + ? WHERE account_number = ?");
        ps.setDouble(1, amount);
        ps.setString(2, accountNumber);
        ps.executeUpdate();
    }

    public void reduceAmount(String accountNumber, double amount) throws SQLException {

        PreparedStatement check = DBConnection.con.prepareStatement(
                "SELECT amount FROM accounts WHERE account_number = ?");
        check.setString(1, accountNumber);
        ResultSet rs = check.executeQuery();
        if (!rs.next())
            throw new SQLException("Account not found!");
        if (rs.getDouble("amount") < amount)
            throw new SQLException("Insufficient amount!");

        PreparedStatement ps = DBConnection.con.prepareStatement(
                "UPDATE accounts SET amount = amount - ? WHERE account_number = ?");
        ps.setDouble(1, amount);
        ps.setString(2, accountNumber);
        ps.executeUpdate();
    }

    public void viewAccount(String accountNumber) throws Exception{
        String sql = "SELECT * FROM accounts WHERE account_number = ?";

        PreparedStatement ps = DBConnection.con.prepareStatement(sql);
        ps.setString(1, accountNumber);
        ResultSet rs = ps.executeQuery();

        if (!rs.next()) {
            System.out.println("Account not found!");
            return;
        }
        System.out.println("\nID: " + rs.getInt("id"));
        System.out.println("Name: " + rs.getString("name"));
        System.out.println("NRC: " + rs.getString("nrc"));
        System.out.println("Phone No: " + rs.getString("phone_no"));
        System.out.println("Account Number: " + rs.getString("account_number"));
        System.out.println("Amount: " + rs.getDouble("amount"));
    }
}
