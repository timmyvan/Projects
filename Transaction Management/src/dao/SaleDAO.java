package dao;

import model.SaleItem;
import java.sql.SQLException;

public interface SaleDAO {

    void saveSaleItem(SaleItem item) throws SQLException;

}