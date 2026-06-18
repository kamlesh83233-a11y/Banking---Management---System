package util;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
     private static final String URL =
            "jdbc:mysql://localhost:3306/Banking_system";

    private static final String USERNAME = "Your_userName";

    private static final String PASSWORD = "Your_password";

    public static Connection getConnection() {

        try {

            return DriverManager.getConnection(
                    URL,
                    USERNAME,
                    PASSWORD
            );

        } catch (Exception e) {

            System.out.println(e.getMessage());
            return null;
        }
    }
}
