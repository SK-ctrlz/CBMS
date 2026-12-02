package database;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    private static File resolveDatabaseFile() {
        File localDb = new File("cbms.db");
        File parentDir = localDb.getAbsoluteFile().getParentFile();
        if (parentDir != null && parentDir.canWrite()) {
            return localDb;
        }
        String localAppData = System.getenv("LOCALAPPDATA");
        File appDir = (localAppData != null && !localAppData.isBlank())
                ? new File(localAppData, "CBMS")
                : new File(System.getProperty("user.home"), ".cbms");
        if (!appDir.exists()) {
            appDir.mkdirs();
        }
        return new File(appDir, "cbms.db");
    }

    public static Connection connect() {
        Connection connection = null;
        try {
            File dbFile = resolveDatabaseFile();
            System.out.println("Database path: " + dbFile.getAbsolutePath());

            String url = "jdbc:sqlite:" + dbFile.getAbsolutePath();
            connection = DriverManager.getConnection(url);

            try (Statement statement = connection.createStatement()) {
                statement.execute("PRAGMA foreign_keys = ON");
            }

            return connection;
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException closeError) {
                    closeError.printStackTrace();
                }
            }
            return null;
        }
    }
}
