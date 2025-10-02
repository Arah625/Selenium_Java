package lh.juicecompany.database.executor;

import lh.juicecompany.database.connection.DatabaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public abstract class AbstractDatabaseQueryExecutor implements DatabaseConnection {
    protected Connection connection;
    protected String url;
    protected String user;
    protected String password;

    protected AbstractDatabaseQueryExecutor(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    protected abstract Connection createConnection();

    @Override
    public void connect() {
        if (connection == null) {
            connection = createConnection();
        }
    }

    @Override
    public Connection getConnection() {
        return connection;
    }

    @Override
    public void disconnect() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

    @Override
    public String executeQuery(String query) {
        connect();
        StringBuilder result = new StringBuilder();
        try (Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                result.append(resultSet.getString(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error executing query: " + e.getMessage();
        } finally {
            try {
                disconnect();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result.toString();
    }

    public int executeUpdate(String query) throws SQLException {
        connect();
        try (Statement statement = connection.createStatement()) {
            return statement.executeUpdate(query);
        } finally {
            disconnect();
        }
    }

    public boolean executeInsert(String query) {
        if (!containsKeyword(query, "INSERT")) {
            throw new IllegalArgumentException("Query does not contain the keyword 'INSERT'");
        }
        return executeUpdateWithResult(query);
    }

    public boolean executeDelete(String query) {
        if (!containsKeyword(query, "DELETE")) {
            throw new IllegalArgumentException("Query does not contain the keyword 'DELETE'");
        }
        return executeUpdateWithResult(query);
    }

    public boolean executeUpdateQuery(String query) {
        if (!containsKeyword(query, "UPDATE")) {
            throw new IllegalArgumentException("Query does not contain the keyword 'UPDATE'");
        }
        return executeUpdateWithResult(query);
    }

    private boolean executeUpdateWithResult(String query) {
        try {
            int result = executeUpdate(query);
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean containsKeyword(String query, String keyword) {
        String upperCaseQuery = query.toUpperCase();
        return upperCaseQuery.contains(keyword);
    }
}
