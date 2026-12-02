package database;

public class DatabaseTest {

    public static void main(String[] args) {
        DatabaseConnection.connect();
        DatabaseInitializer.createTables();
        System.out.println("Database initialization completed!");
    }
}
