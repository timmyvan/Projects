package dao;

import model.PurchaseItem;
import java.sql.SQLException;

public interface PurchaseDAO {

    void savePurchaseItem(PurchaseItem item) throws SQLException;

}