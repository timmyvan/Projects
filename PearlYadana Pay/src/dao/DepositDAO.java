package dao;

import model.Deposit;

import java.sql.SQLException;

public interface DepositDAO {

    void deposit(Deposit deposit) throws SQLException;

}
