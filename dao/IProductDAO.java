package JavaAdvanced.Ss14.FlashSaleEngine.dao;

import JavaAdvanced.Ss14.FlashSaleEngine.entity.Product;

import java.sql.SQLException;
import java.util.List;

public interface IProductDAO {
    void createProduct(Product product) throws SQLException;

    Product getProductById(int id) throws SQLException;

    Product getProductByCode(String productCode) throws SQLException;

    List<Product> getAllProducts() throws SQLException;

    void updateProductStock(int productId, int newStock) throws SQLException;

    void deleteProduct(int id) throws SQLException;

    boolean checkStockAvailability(int productId, int requestedQuantity) throws SQLException;
}
