package dao;

import java.sql.SQLException;

public interface AccountDAO {

    void accountRegister(String name, String nrc, String phoneNo,
                         String accountNumber) throws SQLException;

    void addAmount(String accountNumber, double amount) throws SQLException;

    void reduceAmount(String accountNumber, double amount)
            throws SQLException;

    void viewAccount(String accountNumber) throws Exception;

}
