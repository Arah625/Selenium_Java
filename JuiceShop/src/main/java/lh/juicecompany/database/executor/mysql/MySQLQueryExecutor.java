package lh.juicecompany.database.executor.mysql;

import lh.juicecompany.database.executor.AbstractDatabaseQueryExecutor;
import lh.juicecompany.project.CredentialManager;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class MySQLQueryExecutor extends AbstractDatabaseQueryExecutor {
    private static final String MYSQL_PROPERTIES_FILE = "mysql.properties";
    private static final Map<String, MySQLQueryExecutor> INSTANCES = new HashMap<>();

    private MySQLQueryExecutor(String url, String user, String password) {
        super(url, user, password);
    }

    private static synchronized MySQLQueryExecutor getInstance(String dbName) {
        if (!INSTANCES.containsKey(dbName)) {
            INSTANCES.put(dbName, createInstance(dbName));
        }
        return INSTANCES.get(dbName);
    }

    private static MySQLQueryExecutor createInstance(String dbName) {
        String url = CredentialManager.credentialReader(MYSQL_PROPERTIES_FILE, dbName + "Url");
        String user = CredentialManager.credentialReader(MYSQL_PROPERTIES_FILE, dbName + "Username");
        String password = CredentialManager.credentialReader(MYSQL_PROPERTIES_FILE, dbName + "Password");
        return new MySQLQueryExecutor(url, user, password);
    }

    public static MySQLQueryExecutor getMySqlDbInstance() {
        return getInstance("mysqldb");
    }

    @Override
    protected Connection createConnection() {
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
