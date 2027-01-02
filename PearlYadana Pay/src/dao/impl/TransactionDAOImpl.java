package dao.impl;

import dao.TransactionDAO;
import model.Transaction;
import util.DBConnection;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

public class TransactionDAOImpl implements TransactionDAO {
    public void saveTransaction(Transaction t) throws SQLException{
        String sql = "INSERT INTO `transaction` "
                + "(from_account_number, amount, to_account_number, date) "
                + "VALUES (?, ?, ?, ?)";

        PreparedStatement ps = DBConnection.con.prepareStatement(sql);

        ps.setString(1, t.getFromAccountNumber());
        ps.setDouble(2, t.getAmount());
        ps.setString(3, t.getToAccountNumber());
        ps.setTimestamp(4, Timestamp.valueOf(t.getDate()));
        ps.executeUpdate();
    }
}
