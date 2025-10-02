package lh.juicecompany.database.executor;

import java.sql.SQLException;

public interface DatabaseQueryExecutor {
    void connect();

    void disconnect();

    String executeQuery(String query) throws SQLException;
}
