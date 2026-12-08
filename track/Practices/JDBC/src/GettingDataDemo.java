
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class GettingDataDemo {

    public static void main(String[] args) {

        try {
            //Step 1: Loading Driver 

            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded Successfully!");

            //Step 2: Establishing connection between java program and Database 
            // CommunicationsException SQLSyntaxErrorException SQLException
            String url = "jdbc:mysql://localhost:3306/kodnest";
            String username = "root";
            String password = "root";

            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connection established successfully!");

            //Step 3: creating medium to transfer data
            Statement statement = connection.createStatement();
            System.out.println("Medium created successfully!");

            //Step 4: Executing Query
            String sqlQuery = "SELECT * FROM students";
            ResultSet result = statement.executeQuery(sqlQuery);
            System.out.println("Query execute successfully!");

            // Step 5: Displaying result
            while (result.next()) {
                System.out.println(result.getInt(1) + " " + result.getString(2) + " " + result.getInt(3));
            }

            System.out.println("Displaying result successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
