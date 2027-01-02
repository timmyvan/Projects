package dao;

import model.SaleItem;
import util.DBConnection;

import java.sql.*;

public class SaleDAOImpl implements SaleDAO {

    @Override
    public void saveSaleItem(SaleItem item) throws SQLException {

        String sql = "INSERT INTO sale_item " +
                "(product_id, sale_price, qty, total_amount, sale_date) " +
                "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = DBConnection.con.prepareStatement(sql);

        ps.setInt(1, item.getProductId());
        ps.setDouble(2, item.getSalePrice());
        ps.setInt(3, item.getQty());
        ps.setDouble(4, item.getTotalAmount());
        ps.setDate(5, Date.valueOf(item.getSaleDate()));

        ps.executeUpdate();
    }
}