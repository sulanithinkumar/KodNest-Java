package com.college.gates;
import java.util.Scanner;
import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class App {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        
        Transaction txn = session.beginTransaction();
        exit:while(true) {
        	System.out.println("1.Insert new entry");
        	System.out.println("0.Exit");
        	System.out.println();
        	System.out.println("Enter your choice: ");
        	int choice = scan.nextInt();
        	
        	switch(choice) {
        	case 1: System.out.println("Enter DepId, DepName, DepHead, DepLocation and DepSize: ");
            		Department dep = new Department(scan.nextInt(), scan.next(), scan.next(), scan.next(), scan.nextInt());
            
            		session.persist(dep);
            		break;
        	case 0:System.out.println("Thank You!");
        			break exit;
        	}
        }
        txn.commit();
        session.close();
        factory.close();
        scan.close();
    }
}
