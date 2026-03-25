package JavaAdvanced.Ss14.FlashSaleEngine.dao;

import JavaAdvanced.Ss14.FlashSaleEngine.entity.Order;
import JavaAdvanced.Ss14.FlashSaleEngine.entity.OrderDetail;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public interface IOrderDAO {
    int createOrder(Order order, Connection conn) throws SQLException;

    void createOrderDetails(List<OrderDetail> orderDetails, Connection conn) throws SQLException;

    List<Order> getOrdersByUser(int userId) throws SQLException;

    List<OrderDetail> getOrderDetails(int orderId) throws SQLException;
}
