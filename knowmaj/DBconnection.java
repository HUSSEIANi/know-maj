package knowmaj;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Creates SQL Server database connections using environment-based
 * configuration. Credentials must never be committed to source control.
 */
public final class DBconnection {

    private DBconnection() {
        // Utility class
    }

    public static Connection getConnection() {
        String url = requiredEnvironmentVariable("KNOWMAJ_DB_URL");
        String username = requiredEnvironmentVariable("KNOWMAJ_DB_USERNAME");
        String password = requiredEnvironmentVariable("KNOWMAJ_DB_PASSWORD");

        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException exception) {
            throw new IllegalStateException(
                    "Unable to connect to the KnowMaj database. Verify the database settings.",
                    exception
            );
        }
    }

    private static String requiredEnvironmentVariable(String name) {
        String value = System.getenv(name);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing required environment variable: " + name
            );
        }

        return value;
    }
}
