package com.college.library;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateBook {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Session session = new Configuration()
				.configure("hibernate.cfg.xml")
				.buildSessionFactory()
				.openSession();
		
		Transaction txn = session.beginTransaction();
		
		System.out.println("Enter bookId to update: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		Book refBook = session.find(Book.class, id);
		
		if(refBook != null) {
			System.out.println("Enter new bookName: ");
			refBook.setBookName(sc.nextLine());
			
			System.out.println("Enter new authorName: ");
			refBook.setAuthor(sc.nextLine());
			
			System.out.println("Enter new publisher: ");
			refBook.setPublisher(sc.nextLine());
			
			System.out.println("Enter new price: ");
			refBook.setPrice(sc.nextDouble());
			
		}else {
			System.out.println("Book not found...");
		}
		
		txn.commit();
		session.close();
		sc.close();

	}

}
