
import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnectionDemo {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/kodnest";
        String username = "root";
        String password = "root";

        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connection established successfully!");
            System.out.println("Connection status: " + !connection.isClosed());
        } catch (Exception e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }

    }

}
