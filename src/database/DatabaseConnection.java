package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=student_management_system;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    private static final String USER = "javauser";
    private static final String PASSWORD = "Java@123";

    public static Connection getConnection() {

        try {

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("✅ Database Connected Successfully!");

            return con;

        } catch (SQLException e) {

            System.out.println("❌ Connection Failed!");

            e.printStackTrace();
        }

        return null;
    }
}