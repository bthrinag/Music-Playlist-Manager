
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // MySQL database URL
    private static final String URL =
        "jdbc:mysql://localhost:3306/music_manager";

    // MySQL username
    private static final String USER = "root";

    // MySQL password
    private static final String PASSWORD = "Thrinag@13";
    // Method to establish database connection
    public static Connection getConnection() {

        Connection con = null;

        try {

            con = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println(
                "Database Connected Successfully!"
            );

        } catch (SQLException e) {

            System.out.println(
                "Database Connection Failed!"
            );

            System.out.println(e.getMessage());
        }

        return con;
    }
}
