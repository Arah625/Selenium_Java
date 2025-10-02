package lh.juicecompany.database.executor.postgres;

import lh.juicecompany.database.executor.AbstractDatabaseQueryExecutor;
import lh.juicecompany.project.CredentialManager;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class PostgresQueryExecutor extends AbstractDatabaseQueryExecutor {
    private static final String POSTGRES_PROPERTIES_FILE = "postgres.properties";
    private static final Map<String, PostgresQueryExecutor> INSTANCES = new HashMap<>();

    private PostgresQueryExecutor(String url, String user, String password) {
        super(url, user, password);
    }

    private static synchronized PostgresQueryExecutor getInstance(String dbName) {
        if (!INSTANCES.containsKey(dbName)) {
            INSTANCES.put(dbName, createInstance(dbName));
        }
        return INSTANCES.get(dbName);
    }

    private static PostgresQueryExecutor createInstance(String dbName) {
        String url = CredentialManager.credentialReader(POSTGRES_PROPERTIES_FILE, dbName + "Url");
        String user = CredentialManager.credentialReader(POSTGRES_PROPERTIES_FILE, dbName + "Username");
        String password = CredentialManager.credentialReader(POSTGRES_PROPERTIES_FILE, dbName + "Password");
        return new PostgresQueryExecutor(url, user, password);
    }

    public static PostgresQueryExecutor getPersonalDataInstance() {
        return getInstance("personalData");
    }

    public static PostgresQueryExecutor getBusinessDataInstance() {
        return getInstance("businessData");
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
