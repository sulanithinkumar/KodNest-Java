package com.college.library;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

@Entity
@Table
class Book {
	
	@Id
	int bookId;
	
	@Column
	String bookName;
	
	@Column
	String author;
	
	@Column
	String publisher;
	
	@Column
	double price;
	
	

	Book() {
		super();
	}


	Book(int bookId, String bookName, String author, String publisher, double price) {
		super();
		this.bookId = bookId;
		this.bookName = bookName;
		this.author = author;
		this.publisher = publisher;
		this.price = price;
	
	}


	@Override
	public String toString() {
		return bookId + " " + bookName + " " + author + " " + publisher + " " + price;
	}


	void setBookId(int bookId) {
		this.bookId = bookId;
	}


	void setBookName(String bookName) {
		this.bookName = bookName;
	}


	void setAuthor(String author) {
		this.author = author;
	}


	void setPublisher(String publisher) {
		this.publisher = publisher;
	}


	void setPrice(double price) {
		this.price = price;
	}
	
	
}
