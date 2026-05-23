package app.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnection {
    private static final String DEFAULT_URL = "jdbc:sqlite:football_results_system.db";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";

    private DatabaseConnection() {}

    public static Connection getConnection() throws SQLException {
        String url = getConfig("football.db.url", "FOOTBALL_DB_URL", DEFAULT_URL);
        String user = getConfig("football.db.user", "FOOTBALL_DB_USER", DEFAULT_USER);
        String password = getConfig("football.db.password", "FOOTBALL_DB_PASSWORD", DEFAULT_PASSWORD);

        loadDriver(url);

        if (url.startsWith("jdbc:sqlite:")) {
            return DriverManager.getConnection(url);
        }
        return DriverManager.getConnection(url, user, password);
    }

    public static String getConfiguredUrl() {
        return getConfig("football.db.url", "FOOTBALL_DB_URL", DEFAULT_URL);
    }

    public static boolean isSQLite(Connection connection) throws SQLException {
        return connection.getMetaData().getURL().startsWith("jdbc:sqlite:");
    }

    public static boolean isMySQL(Connection connection) throws SQLException {
        return connection.getMetaData().getURL().startsWith("jdbc:mysql:");
    }

    private static String getConfig(String propertyName, String environmentName, String defaultValue) {
        String systemPropertyValue = System.getProperty(propertyName);
        if (systemPropertyValue != null && !systemPropertyValue.isBlank()) {
            return systemPropertyValue;
        }
        String environmentValue = System.getenv(environmentName);
        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue;
        }
        return defaultValue;
    }

    private static void loadDriver(String url) throws SQLException {
        try {
            if (url.startsWith("jdbc:sqlite:")) {
                Class.forName("org.sqlite.JDBC");
            } else if (url.startsWith("jdbc:mysql:")) {
                Class.forName("com.mysql.cj.jdbc.Driver");
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException("Database driver was not found for URL: " + url, e);
        }
    }
}
