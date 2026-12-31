package com.college.library;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteBook {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Session session = new Configuration()
				.configure("hibernate.cfg.xml")
				.buildSessionFactory()
				.openSession();
		
		Transaction txn = session.beginTransaction();
		
		System.out.println("Enter BookID to delete: ");
		int id = sc.nextInt();
		
		Book refBook = session.find(Book.class, id);
		
		if(refBook != null) {
			session.remove(refBook);
		} else {
			System.out.println("Book not found");
		}
		
		txn.commit();
		session.close();
		sc.close();

	}

}
