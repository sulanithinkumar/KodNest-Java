
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class StandardWay {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Connection connection = null;
        PreparedStatement pstmt = null;
        ResultSet result = null;

        String driverPath = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/kodnest";
        String username = "root";
        String password = "root";
        String query = "SELECT * FROM students WHERE sid = ?";

        try {
            Class.forName(driverPath);
            connection = DriverManager.getConnection(url, username, password);
            pstmt = connection.prepareStatement(query);

            System.out.println("Enter student ID : ");
            int sid = scanner.nextInt();
            pstmt.setInt(1, sid);

            result = pstmt.executeQuery();

            if (result.next()) {

                System.out.println(result.getInt(1) + " " + result.getString(2) + " " + result.getInt(3));
            } else {

                System.out.println("Invalid student ID : " + sid);
            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            try {
                if (connection != null) {
                    connection.close();
                }
                if (pstmt != null) {
                    pstmt.close();
                }
                if (result != null) {
                    result.close();
                }
                if (scanner != null) {
                    scanner.close();
                }

            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

    }

}
