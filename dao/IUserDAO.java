package JavaAdvanced.Ss14.FlashSaleEngine.dao;

import JavaAdvanced.Ss14.FlashSaleEngine.entity.User;

import java.sql.SQLException;
import java.util.List;

public interface IUserDAO {
    void createUser(User user) throws SQLException;

    User getUserById(int id) throws SQLException;

    void updateUser(User user) throws SQLException;

    void deleteUser(int id) throws SQLException;

    List<User> getAllUsers() throws SQLException;
}
