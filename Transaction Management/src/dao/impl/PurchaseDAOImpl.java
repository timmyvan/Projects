package dao;

import model.PurchaseItem;
import util.DBConnection;

import java.sql.*;

public class PurchaseDAOImpl implements PurchaseDAO {

    @Override
    public void savePurchaseItem(PurchaseItem item) throws SQLException {

        String sql = "INSERT INTO purchase_item " +
                "(product_id, purchase_price, qty, total_price) " +
                "VALUES (?, ?, ?, ?)";

        PreparedStatement ps = DBConnection.con.prepareStatement(sql);

        ps.setInt(1, item.getProductId());
        ps.setDouble(2, item.getPurchasePrice());
        ps.setInt(3, item.getQty());
        ps.setDouble(4, item.getTotalPrice());

        ps.executeUpdate();
    }
}