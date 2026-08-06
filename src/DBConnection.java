import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String url = "jdbc:mysql://localhost:3307/financialInsights";
    private static final String password = "";
    private static final String user = "root";

    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(url, user,password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
