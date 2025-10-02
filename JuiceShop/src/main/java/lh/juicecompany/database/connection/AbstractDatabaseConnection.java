package lh.juicecompany.database.connection;

import java.sql.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class AbstractDatabaseConnection implements DatabaseConnection {
    private static final Map<String, DatabaseConnection> INSTANCES = new ConcurrentHashMap<>();
    protected String url;
    protected String user;
    protected String password;
    private Connection connection;

    protected AbstractDatabaseConnection(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public static synchronized DatabaseConnection getInstance(Class<? extends DatabaseConnection> clazz, String url, String user, String password) {
        String key = clazz.getName() + ":" + url + ":" + user + ":" + password;
        if (!INSTANCES.containsKey(key)) {
            try {
                INSTANCES.put(key, clazz.getDeclaredConstructor(String.class, String.class, String.class)
                                        .newInstance(url, user, password));
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return INSTANCES.get(key);
    }

    protected Connection createConnection() {
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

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
    public String executeQuery(String query) throws SQLException {
        if (connection == null) {
            throw new IllegalStateException("Connection has not been established.");
        }
        try (Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(query);
            StringBuilder result = new StringBuilder();
            while (resultSet.next()) {
                result.append(resultSet.getString(1)).append("\n");
            }
            return result.toString();
        }
    }
}
