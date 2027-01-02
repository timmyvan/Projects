package dao;

import model.Withdraw;

import java.sql.SQLException;

public interface WithdrawDAO {

    void withdraw(Withdraw withdraw) throws SQLException;

}
