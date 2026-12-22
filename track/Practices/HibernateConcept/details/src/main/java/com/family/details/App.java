package com.family.details;


import java.util.Scanner;
import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
    	
    	
//    	Step 1: Load Configuration
    	Configuration cfg = new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	
//    	Step 2: Build SessionFactory
    	SessionFactory factory = cfg.buildSessionFactory();
    	
//    	Step 3: Open Session
    	Session session = factory.openSession();
    	
//    	Step 4: Start Transaction
    	Transaction tx = session.beginTransaction();
    	
    	System.out.println("Enter persons details to add: ");
    	int count = sc.nextInt();
    	sc.nextLine();
    	Person arr[] = new Person[count];
    	
    	for(int i=0; i<count; i++) {
    		System.out.println("Enter person" + (i+1) + " Name, gender, age, profession");
    		String name = sc.nextLine();
    		String gender = sc.next();
    		int age = sc.nextInt();
    		sc.nextLine();
    		String profession = sc.nextLine();
    		
        	arr[i]= new Person(name, gender, age, profession);
    		
    	}
    	
//    	Step 5: Execute the process
    	
    	for(Person person : arr) {
    		session.persist(person);
    	}
    	
    	
//    	Step 6: Commit transaction
    	tx.commit();
    	
//    	Step 7: Close session & factory
    	session.close();
    	factory.close();
    }
}
