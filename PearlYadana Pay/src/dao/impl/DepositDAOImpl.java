package dao.impl;

import dao.DepositDAO;
import model.Deposit;
import util.DBConnection;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

public class DepositDAOImpl implements DepositDAO {
    public void deposit(Deposit deposit) throws SQLException {
        PreparedStatement ps = DBConnection.con.prepareStatement(
                "INSERT INTO deposit (account_number, amount, date) VALUES (?, ?, ?)");
        ps.setString(1, deposit.getAccountNumber());
        ps.setDouble(2, deposit.getAmount());
        ps.setTimestamp(3, Timestamp.valueOf(deposit.getDate()));
        ps.executeUpdate();
    }
}
