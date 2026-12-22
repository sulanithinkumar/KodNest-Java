package com.hibernate.sample;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
    	
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter name, gender, salary");
    	employee emp = new employee(sc.next(), sc.next(), sc.nextDouble());
        
    	
    	// Step 1: Load Configuration
    	Configuration conf = new Configuration();
    	conf.configure("hibernate.cfg.xml");
    	
    	// Step 2: Build Session factory
    	SessionFactory factory = conf.buildSessionFactory();
    	
    	// Step 3: Open session
    	Session session = factory.openSession();
    	
    	// Step 4: start Transaction
    	Transaction tx = session.beginTransaction();
    	
    	//Step 5: execution
    	session.persist(emp);
    	
    	// Step 6: commit transaction
    	tx.commit();
    	
    	session.close();
    	factory.close();
    	
    	
    }
}
