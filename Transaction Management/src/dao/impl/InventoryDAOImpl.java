package dao.impl;

import dao.InventoryDAO;
import model.Inventory;
import util.DBConnection;

import java.sql.*;

public class InventoryDAOImpl implements InventoryDAO {

    @Override
    public void createInventory(int productId) throws SQLException {

        String sql = "INSERT INTO inventory " +
                "(product_id, purchase_price, sale_price, qty, updated_at) " +
                "VALUES (?, 0, 0, 0, ?)";

        PreparedStatement ps = DBConnection.con.prepareStatement(sql);

        ps.setInt(1, productId);
        ps.setDate(2, Date.valueOf(java.time.LocalDate.now()));

        ps.executeUpdate();
    }

    @Override
    public void addStock(Inventory inventory) throws SQLException {

        String sql = "UPDATE inventory SET purchase_price = ?, " +
                "qty = qty + ?, updated_at = ? WHERE product_id = ?";

        PreparedStatement ps = DBConnection.con.prepareStatement(sql);

        ps.setDouble(1, inventory.getPurchasePrice());
        ps.setInt(2, inventory.getQty());
        ps.setDate(3, Date.valueOf(java.time.LocalDate.now()));
        ps.setInt(4, inventory.getProductId());

        if (ps.executeUpdate() == 0) {
            throw new SQLException("Inventory not found!");
        }
    }

    @Override
    public void reduceStock(Inventory inventory) throws SQLException {

        String sql = "UPDATE inventory SET sale_price = ?, " +
                "qty = qty - ?, updated_at = ? " +
                "WHERE product_id = ? AND qty >= ?";

        PreparedStatement ps = DBConnection.con.prepareStatement(sql);

        ps.setDouble(1, inventory.getSalePrice());
        ps.setInt(2, inventory.getQty());
        ps.setDate(3, Date.valueOf(java.time.LocalDate.now()));
        ps.setInt(4, inventory.getProductId());
        ps.setInt(5, inventory.getQty());

        if (ps.executeUpdate() == 0) {
            throw new SQLException("Insufficient stock or product not found!");
        }
    }

    @Override
    public void viewInventory() throws Exception {

        String sql = "SELECT p.id, p.name, p.code, i.qty, " +
                "i.purchase_price, i.sale_price " +
                "FROM product p " +
                "JOIN inventory i ON p.id = i.product_id";

        PreparedStatement ps = DBConnection.con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n================ INVENTORY ================");

        System.out.printf("%-10s %-18s %-12s %-10s %-12s %-12s%n",
                "ID", "Name", "Code", "Quantity", "Buy Price", "Sale Price");

        while (rs.next()) {

            System.out.printf("%-10d %-18s %-12s %-10d %-12.2f %-12.2f%n",
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("code"),
                    rs.getInt("qty"),
                    rs.getDouble("purchase_price"),
                    rs.getDouble("sale_price"));
        }

        System.out.println("============================================");

        rs.close();
        ps.close();
    }
}