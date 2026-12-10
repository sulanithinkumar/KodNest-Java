import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeletingRecord {
	
	public static void main(String[] args) {
		Connection connection = null;
		PreparedStatement pStatement = null;
		Scanner scanner = new Scanner(System.in);
		
		String driverPath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/kodnest?user=root&password=root";
		String query = "DELETE FROM employees WHERE emp_id = ?";
		
		try {
			Class.forName(driverPath);
			connection = DriverManager.getConnection(url);
			pStatement = connection.prepareStatement(query);
			
			System.out.println("Enter empId which want to Delete: ");
			int empId = scanner.nextInt();
			
			pStatement.setInt(1, empId);
			int noOfRowsAffected = pStatement.executeUpdate();
			
			System.out.println( noOfRowsAffected + " rows Affected!");
			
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
