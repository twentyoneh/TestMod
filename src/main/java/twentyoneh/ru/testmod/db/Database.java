package twentyoneh.ru.testmod.db;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

public final class Database {
    private static HikariDataSource DS;

    public static void init() {
        String url  = System.getenv().getOrDefault("DB_URL", "jdbc:postgresql://localhost:5432/mc");
        String user = System.getenv().getOrDefault("DB_USER", "postgres");
        String pass = System.getenv().getOrDefault("DB_PASSWORD", "postgres");

        HikariConfig cfg = new HikariConfig();
        cfg.setJdbcUrl(url);
        cfg.setUsername(user);
        cfg.setPassword(pass);
        cfg.setMaximumPoolSize(5);
        cfg.setPoolName("TestModPool");
        DS = new HikariDataSource(cfg);
    }

    public static void close() { if (DS != null) DS.close(); }

    public static void ensureMigrations() throws SQLException {
        try (Connection c = DS.getConnection()) {
            c.createStatement().executeUpdate(
                    "CREATE TABLE IF NOT EXISTS messages (" +
                            "id SERIAL PRIMARY KEY, " +
                            "uuid UUID NOT NULL, " +
                            "text VARCHAR(256) NOT NULL)"
            );
        }
    }

    public static void insertMessage(UUID uuid, String text) throws SQLException {
        try (Connection c = DS.getConnection();
             PreparedStatement ps = c.prepareStatement("INSERT INTO messages(uuid, text) VALUES (?, ?)")) {
            ps.setObject(1, uuid);
            ps.setString(2, text);
            ps.executeUpdate();
        }
    }
}
