package com.college.library;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ReadBook {
    public static void main(String[] args) {

    	Scanner sc = new Scanner(System.in);
    	
    	Session session = new Configuration()
    			.configure("hibernate.cfg.xml")
    			.buildSessionFactory()
    			.openSession();
    	
    	Transaction txn = session.beginTransaction();
    	
    	System.out.println("Enter bookId fetch details: ");
    	
//    	Book refBook = session.find(Book.class, sc.nextInt());
    	Book refBook = session.get(Book.class, sc.nextInt());
    	System.out.println(refBook);
    	
    	txn.commit();
    	
    	session.close();
    }
}
