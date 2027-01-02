package dao;

import model.Transaction;

import java.sql.SQLException;

public interface TransactionDAO {

    void saveTransaction(Transaction transaction) throws SQLException;

}
