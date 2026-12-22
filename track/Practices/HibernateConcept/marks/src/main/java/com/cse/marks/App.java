package com.cse.marks;

import java.util.Scanner;
import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class App 
{
    public static void main( String[] args )
    {
    	
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        
        SessionFactory factory = cfg.buildSessionFactory();
        
        Session session = factory.openSession();
        
        Transaction tx = session.beginTransaction();
        
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter no of details need to insert: ");
        int count = scan.nextInt();
        scan.nextLine();
        
        Student arr[] = new Student[count];
        
        for(int i=0; i<arr.length; i++) {
        	System.out.println("Enter Sid | Sname | Subject1 | Marks1 | Subject2 | Marks2 | Subject3 | Marks3");
        	
        	int id = scan.nextInt();
        	scan.nextLine();
        	String name = scan.nextLine();
        	String s1 = scan.nextLine();
        	double m1 = scan.nextDouble();
        	scan.nextLine();
        	String s2 = scan.nextLine();
        	double m2 = scan.nextDouble();
        	scan.nextLine();
        	String s3 = scan.nextLine();
        	double m3 = scan.nextDouble();
        	scan.nextLine();
        	
        	arr[i] = new Student(id, name, s1, m1, s2, m2, s3, m3);
        	
        }
        
        for(Student s : arr) {
        	session.persist(s);
        }
        
        tx.commit();
        
        session.close();
        factory.close();        
        
        
    }
}
