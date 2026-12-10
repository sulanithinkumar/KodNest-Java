import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;


public class UpdatingValue {

	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement pStatement = null;
		Scanner scanner = new Scanner(System.in);
		
		String driverPath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/kodnest?user=root&password=root";
		String query = "UPDATE employees SET emp_name = ? WHERE emp_id = ?";
		
		try {
			Class.forName(driverPath);
			connection = DriverManager.getConnection(url);
			pStatement = connection.prepareStatement(query);
			
			System.out.println("Enter empId which want to update: ");
			int empId = scanner.nextInt();
			
			System.out.println("Enter new value: ");
			String newValue = scanner.next();
			
			pStatement.setInt(2, empId);
			pStatement.setString(1, newValue);
			
			int noOfRowsAffected = pStatement.executeUpdate();
			
			System.out.println( noOfRowsAffected + " rows updated!");
			
		}catch(Exception e) {
			
			e.printStackTrace();
			
		} finally {
			try {
				if(connection != null) connection.close();
				if(pStatement != null) pStatement.close();
				if(scanner != null) scanner.close();
				
			}catch(Exception e) {
				e.printStackTrace();
			}
		}

	}

}
