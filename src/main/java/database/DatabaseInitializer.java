package database;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void createTables() {
        Connection connection = DatabaseConnection.connect();

        if (connection == null) {
            System.out.println("Database initialization failed: No connection!");
            return;
        }

        try (connection;
             Statement statement = connection.createStatement()) {

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS users (
                        user_id INTEGER PRIMARY KEY AUTOINCREMENT,
                        name TEXT NOT NULL,
                        phone TEXT,
                        email TEXT,
                        address TEXT,
                        registered_date TEXT
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS departments (
                        department_id INTEGER PRIMARY KEY AUTOINCREMENT,
                        department_name TEXT NOT NULL UNIQUE,
                        head_name TEXT,
                        contact_email TEXT,
                        description TEXT
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS staff (
                        staff_id INTEGER PRIMARY KEY AUTOINCREMENT,
                        name TEXT NOT NULL,
                        phone TEXT,
                        email TEXT,
                        department_id INTEGER NOT NULL,
                        designation TEXT,
                        FOREIGN KEY (department_id) REFERENCES departments(department_id)
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS complaints (
                        complaint_id INTEGER PRIMARY KEY AUTOINCREMENT,
                        user_id INTEGER NOT NULL,
                        department_id INTEGER NOT NULL,
                        category TEXT NOT NULL,
                        subject TEXT NOT NULL,
                        description TEXT,
                        priority TEXT NOT NULL,
                        status TEXT NOT NULL,
                        created_date TEXT,
                        FOREIGN KEY (user_id) REFERENCES users(user_id),
                        FOREIGN KEY (department_id) REFERENCES departments(department_id)
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS complaint_assignments (
                        assignment_id INTEGER PRIMARY KEY AUTOINCREMENT,
                        complaint_id INTEGER NOT NULL,
                        staff_id INTEGER NOT NULL,
                        assigned_date TEXT,
                        remarks TEXT,
                        status TEXT NOT NULL,
                        FOREIGN KEY (complaint_id) REFERENCES complaints(complaint_id),
                        FOREIGN KEY (staff_id) REFERENCES staff(staff_id)
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS feedback (
                        feedback_id INTEGER PRIMARY KEY AUTOINCREMENT,
                        complaint_id INTEGER NOT NULL,
                        user_id INTEGER NOT NULL,
                        rating INTEGER NOT NULL,
                        comments TEXT,
                        feedback_date TEXT,
                        FOREIGN KEY (complaint_id) REFERENCES complaints(complaint_id),
                        FOREIGN KEY (user_id) REFERENCES users(user_id)
                    )
                    """);

            statement.execute("""
                    CREATE UNIQUE INDEX IF NOT EXISTS idx_users_phone_unique
                    ON users (TRIM(phone))
                    WHERE phone IS NOT NULL AND TRIM(phone) <> ''
                    """);

            statement.execute("""
                    CREATE UNIQUE INDEX IF NOT EXISTS idx_users_email_unique
                    ON users (LOWER(TRIM(email)))
                    WHERE email IS NOT NULL AND TRIM(email) <> ''
                    """);

            System.out.println("All CBMS database tables and indexes are ready!");

        } catch (Exception e) {
            System.out.println("Error initializing database!");
            e.printStackTrace();
        }
    }
}
