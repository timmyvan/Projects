
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection con;

    public static void connect() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/transaction_management";
        String username = "root";
        String password = "timmy17";

        con = DriverManager.getConnection(url, username, password);
    }
}
