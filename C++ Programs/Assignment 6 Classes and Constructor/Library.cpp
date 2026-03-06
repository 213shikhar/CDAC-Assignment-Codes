#include "Library.h"
#include <iostream>
using namespace std;

// Constructor
LibraryBook::LibraryBook(int id, const string& bookTitle, const string& bookAuthor)
    : bookID(id), title(bookTitle), author(bookAuthor), availability(true) {}

// Function to issue a book
void LibraryBook::issueBook() {
    if (availability) {
        availability = false;
        std::cout << "Book '" << title << "' has been issued successfully." << std::endl;
    } else {
        std::cout << "Sorry, '" << title << "' is currently unavailable." << std::endl;
    }
}

// Function to return a book
void LibraryBook::returnBook() {
    if (!availability) {
        availability = true;
        std::cout << "Book '" << title << "' has been returned successfully." << std::endl;
    } else {
        std::cout << "This book is already in the library." << std::endl;
    }
}

// Function to display book details
void LibraryBook::displayDetails() const {
    cout << "ID: " << bookID << endl;
    cout << "Title: " << title << endl;
    cout << "Author: " << author << endl;
    cout << "Status: " << (availability ? "Available" : "Issued") << endl;
}