package com.sample.Demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class App 
{
    public static void main( String[] args ) {
    	Scanner scanner = new Scanner(System.in);
    	
        Connection connection = null;
        PreparedStatement pStatement = null;
        
        String driverPath = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/kodnest?user=root&password=root";
        String query = "INSERT INTO department VALUES(?, ?, ?, ?)";
        
        try {
        	Class.forName(driverPath);
        	connection = DriverManager.getConnection(url);
        	pStatement  = connection.prepareStatement(query);
        	
        	exit : while(true){
        		
        		System.out.println("Enter 1. To insert data | 2. Exit");
        		int choice = scanner.nextInt();
        		
        		switch(choice) {
        		
        		case 1: System.out.println("Enter values followed by depId, depName, depLocation and depSize");
        				int depId = scanner.nextInt();
        				scanner.nextLine();
        				String depName = scanner.nextLine();
        				String depLocation = scanner.nextLine();
        				
        				int depSize = scanner.nextInt();
        				
        				pStatement.setInt(1, depId);
        				pStatement.setString(2, depName);
        				pStatement.setString(3, depLocation);
        				pStatement.setInt(4, depSize);
        				
        				pStatement.addBatch();
        				
        				break;
        			
        		case 2:
        			break exit;
        			
        		default: System.out.println("Invalid input");
        		}
        	}
        	
        	int result[] = pStatement.executeBatch();
        	
        	for(int i : result) {
        		
        		System.out.println(i + " row(s) affected");
        	}
        	
        	
        } catch(Exception e) {
        	e.printStackTrace();
        } finally {
        	
        	try {
        		if(connection != null) connection.close();
            	if(pStatement != null) pStatement.close();
            	if(scanner != null) scanner.close();
        	} catch(Exception e) {
        		e.printStackTrace();
        	}
        }
        
    }
}
