package dao;

import model.Product;
import java.sql.SQLException;

public interface ProductDAO {

    int saveProduct(Product product) throws SQLException;

}