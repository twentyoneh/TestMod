package twentyoneh.ru.testmod.db;

public final class DbMigrations {
    public static void run() {
        try {
            Database.ensureMigrations();
        } catch (Exception e) {
            throw new RuntimeException("Failed to run DB migrations", e);
        }
    }
}
