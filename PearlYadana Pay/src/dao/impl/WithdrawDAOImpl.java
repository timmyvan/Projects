package dao.impl;

import dao.WithdrawDAO;
import model.Withdraw;
import util.DBConnection;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

public class WithdrawDAOImpl implements WithdrawDAO {
    public void withdraw(Withdraw withdraw) throws SQLException{
        String sql = "INSERT INTO withdraw (account_number, amount, date) VALUES (?, ?, ?)";

        PreparedStatement ps = DBConnection.con.prepareStatement(sql);

        ps.setString(1, withdraw.getAccountNumber());
        ps.setDouble(2, withdraw.getAmount());
        ps.setTimestamp(3, Timestamp.valueOf(withdraw.getDate()));
        ps.executeUpdate();
    }
}
