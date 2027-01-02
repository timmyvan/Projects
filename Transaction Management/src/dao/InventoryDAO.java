package dao;

import model.Inventory;
import java.sql.SQLException;

public interface InventoryDAO {

    void createInventory(int productId) throws SQLException;

    void addStock(Inventory inventory) throws SQLException;

    void reduceStock(Inventory inventory) throws SQLException;

    void viewInventory() throws Exception;

}