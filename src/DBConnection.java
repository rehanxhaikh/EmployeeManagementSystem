import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static String url = "jdbc:mysql://localhost:3306/employee_db";
    static String username = "root";
    static String password = "11111";

    public static Connection getConnection() {

        try {

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected");

            return con;

        } catch (Exception e) {

            System.out.println(e);

            return null;
        }
    }
}