package JavaAdvanced.Ss14.FlashSaleEngine.dao;

import JavaAdvanced.Ss14.FlashSaleEngine.util.DatabaseConnectionManager;

public abstract class BaseDAO {
    protected final DatabaseConnectionManager dbManager;

    protected BaseDAO() {
        this.dbManager = DatabaseConnectionManager.getInstance();
    }
}
