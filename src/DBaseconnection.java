import java.sql.Connection;
import java.sql.DriverManager;

public class DBaseconnection {
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "password"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
