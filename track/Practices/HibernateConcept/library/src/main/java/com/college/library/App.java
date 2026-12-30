package com.college.library;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

    	Scanner sc = new Scanner(System.in);
    	
    	Session session = new Configuration()
    			.configure("hibernate.cfg.xml")
    			.buildSessionFactory()
    			.openSession();
    	
    	Transaction txn = session.beginTransaction();
    	
    	System.out.println("Enter bookId, bookName, author, publisher and price: ");
    	Book book = new Book(sc.nextInt(), sc.next(), sc.next(), sc.next(), sc.nextDouble());
    	
    	session.persist(book);
    	
    	txn.commit();
    	
    	session.close();
    }
}
