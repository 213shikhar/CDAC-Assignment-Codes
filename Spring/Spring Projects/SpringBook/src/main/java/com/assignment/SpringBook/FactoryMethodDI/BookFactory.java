package com.assignment.SpringBook.FactoryMethodDI;
// create the factory method here
public class BookFactory {
	public static Book getBook() {
		return new Book(102, "Eat That Frog", "Brain Tracy");
	}
}