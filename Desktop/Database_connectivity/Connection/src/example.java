import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class example {
    public static void main(String[] args) {
        // Replace these with your actual DB info
        String url = "jdbc:mysql://localhost:3306/testdb"; // <-- change "testdb" to your DB name
        String username = "root";                           // <-- your MySQL username
        String password = "anita346";               // <-- your MySQL password

        try {
            // Load JDBC driver (optional in modern versions, but safe to include)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Attempt connection
            Connection conn = DriverManager.getConnection(url, username, password);

            System.out.println("✅ Connection successful!");
            conn.close();

        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Failed to connect to database.");
            e.printStackTrace();
        }
    }
}

