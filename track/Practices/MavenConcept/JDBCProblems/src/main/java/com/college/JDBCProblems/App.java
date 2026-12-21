package com.college.JDBCProblems;

import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class App {
    public static void main(String[] args) {
    	Scanner scan = new Scanner(System.in);
    	
    	System.out.println("Enter sid, sname, age, gender, college");
    	int id = scan.nextInt();
    	scan.nextLine();
    	String name = scan.nextLine();
    	int age = scan.nextInt();
    	scan.nextLine();
    	String gender = scan.nextLine();
    	String college = scan.nextLine();
    	
    	System.out.println("Enter addId, houseNum, colony, village, district, state, country");
    	int addId = scan.nextInt();
    	int houseNum = scan.nextInt();
    	scan.nextLine();
    	String colony = scan.nextLine();
    	String village = scan.nextLine();
    	String district = scan.nextLine();
    	String state = scan.nextLine();
    	String country = scan.nextLine();
    	
    	Address add = new Address(addId, houseNum, colony, village, district, state, country);
    	
    	Student std = new Student(id, name, age, gender, college, add);
    	
    	System.out.println(std);
    	
    	Connection connection = null;
    	PreparedStatement ps1 = null;
    	PreparedStatement ps2 = null;
    	
    	String dPath = "com.mysql.cj.jdbc.Driver";
    	String url = "jdbc:mysql://localhost:3306/college?user=root&password=root";
    	
    	String query1 = "INSERT INTO address VALUES(?, ?, ?, ?, ?, ?, ?)";
    	String query2 = "INSERT INTO student VALUES(?, ?, ?, ?, ?, ?)";
    	
    	try {
    		Class.forName(dPath);
    		connection = DriverManager.getConnection(url);
    		ps1 = connection.prepareStatement(query1);
    		ps2 = connection.prepareStatement(query2);
    		
    		ps1.setInt(1, add.getAddId());
    		ps1.setInt(2, add.getHouseNum());
    		ps1.setString(3, add.getColony());
    		ps1.setString(4, add.getVillage());
    		ps1.setString(5, add.getDistrict());
    		ps1.setString(6, add.getState());
    		ps1.setString(7, add.getCountry());
    		
    		ps2.setInt(1, std.getId());
    		ps2.setString(2, std.getName());
    		ps2.setInt(3, std.getAge());
    		ps2.setString(4, std.getGender());
    		ps2.setString(5, std.getCollege());
    		ps2.setInt(6, std.addId.getAddId());
    		
    		int nora1 = ps1.executeUpdate();
    		int nora2 = ps2.executeUpdate();
    		
    		System.out.println(nora1 + ", " + nora2 + "row(s) affected.");
    		
    	} catch(Exception e) {
    		e.printStackTrace();
    	}
    	
    	finally {
    		try {
    			
    			if(connection != null) connection.close();
    			if(ps1 != null) ps1.close();
    			if(ps2 != null) ps2.close();
    			if(scan != null) scan.close();
    			
    		}catch(Exception e) {
    			e.printStackTrace();
    		}
    	}
    	
    }
}
