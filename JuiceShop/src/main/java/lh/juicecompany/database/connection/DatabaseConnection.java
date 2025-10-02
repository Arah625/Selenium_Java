package lh.juicecompany.database.connection;

import java.sql.Connection;
import java.sql.SQLException;

public interface DatabaseConnection {
    void connect();

    Connection getConnection();

    void disconnect() throws SQLException;

    String executeQuery(String query) throws SQLException;
}
