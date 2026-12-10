import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertingRecord {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		Connection connection = null;
		PreparedStatement pStatement = null;
		
		String driverPath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/kodnest";
		String username = "root";
		String pwd = "root";
		String query = "INSERT INTO employees VALUES(?, ?, ?, ?)";
		
		try {
			Class.forName(driverPath);
			connection = DriverManager.getConnection(url, username, pwd);
			pStatement = connection.prepareStatement(query);
			
			System.out.println("Enter details followed by empId, empName, gender and salary: ");
			int empId = scanner.nextInt();
			String empName = scanner.next();
			String gender = scanner.next();
			double salary = scanner.nextDouble();
			
			pStatement.setInt(1, empId);
			pStatement.setString(2, empName);
			pStatement.setString(3, gender);
			pStatement.setDouble(4, salary);
			
			int noOfRowsAffected = pStatement.executeUpdate();
			
			System.out.println(noOfRowsAffected + " rows affected");
			
			
		}catch(Exception e) {
			
			e.printStackTrace();
			
		}finally {
			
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
