import java.sql.Connection;
import java.sql.DriverManager;

public class TestJDBC {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mysql", "root", ""
            );
            System.out.println("JDBC Connected: " + (con != null));
        } catch (Exception e) {
            System.out.println("Connection Error");
            e.printStackTrace();
        }
    }
}
