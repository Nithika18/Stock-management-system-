import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestDB {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/stockdb?useSSL=false&allowPublicKeyRetrieval=true";
        String user = "root";  
        String pass = "123456789"; 

        try {
            System.out.println("Connecting to MySQL...");
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("SUCCESS! Connected to MySQL database.");
            con.close();
        } 
        catch (SQLException e) {
            System.out.println("FAILED to connect!");
            e.printStackTrace();  
        }
    }
}
