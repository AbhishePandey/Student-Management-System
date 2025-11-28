// import java.sql.Connection;
// import java.sql.DriverManager;
// import java.sql.SQLException;

// public class DBConnection {

//     // Yaha apna MySQL ka url, username, password lagao
//     private static final String URL = "jdbc:mysql://localhost:3306/studentdbb?useSSL=false&allowPublicKeyRetrieval=true";
//     private static final String USERNAME = "root";
//     private static final String PASSWORD = "Abhi@1234";  // apna password

//     public static Connection getConnection() throws SQLException {
//         try {
//             Class.forName("com.mysql.cj.jdbc.Driver");
//         } catch (ClassNotFoundException ex) {
//             System.err.println("MySQL JDBC Driver not found. Add mysql-connector jar to classpath.");
//             ex.printStackTrace();
//         }
//         return DriverManager.getConnection(URL, USERNAME, PASSWORD);
//     }
// }



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // JDBC driver load karo
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Database URL, username aur password
            String url = "jdbc:mysql://localhost:3306/studentdbb";
            String username = "root";          // apna MySQL username
            String password = "Abhi@1234"; // apna MySQL password

            conn = DriverManager.getConnection(url, username, password);
            System.out.println("✅ Connection Successful!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Connection Failed!");
            e.printStackTrace();
        }
        return conn;
    }

    // Test karne ke liye main method
    public static void main(String[] args) {
        getConnection();
    }
}
