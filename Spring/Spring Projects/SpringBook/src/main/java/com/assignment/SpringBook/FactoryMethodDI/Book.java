package com.assignment.SpringBook.FactoryMethodDI;

public class Book {
	int bookId;
	String bookName;
	String authorName;
	
	public Book() {
		super();
	}

	public Book(int bookId, String bookName, String authorName) {
		super();
		this.bookId = bookId;
		this.bookName = bookName;
		this.authorName = authorName;
	}

	@Override
	public String toString() {
		return "Book [bookId=" + bookId + ", bookName=" + bookName + ", authorName=" + authorName + "]";
	}
	
}
