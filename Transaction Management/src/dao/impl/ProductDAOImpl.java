package dao;

import model.Product;
import util.DBConnection;

import java.sql.*;

public class ProductDAOImpl implements ProductDAO {

    @Override
    public int saveProduct(Product product) throws SQLException {

        String sql = "INSERT INTO product (name, code, is_stock) VALUES (?, ?, ?)";

        PreparedStatement ps = DBConnection.con.prepareStatement(sql);

        ps.setString(1, product.getName());
        ps.setString(2, product.getCode());
        ps.setBoolean(3, product.isStock());

        ps.executeUpdate();

        String query = "SELECT LAST_INSERT_ID()";

        PreparedStatement ps2 = DBConnection.con.prepareStatement(query);

        ResultSet rs = ps2.executeQuery();

        if (rs.next()) {
            return rs.getInt(1);
        }

        throw new SQLException("Product ID not found!");
    }
}