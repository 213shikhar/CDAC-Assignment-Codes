#include <iostream>
#include "Library.h"
using namespace std;
int main() {
    // Create a LibraryBook object
    LibraryBook book1(101, "The C++ Programming Language", "Bjarne Stroustrup");

    // Display initial details
    book1.displayDetails();

    // Issue the book
    book1.issueBook();
    book1.displayDetails();

    // Try to issue it again
    book1.issueBook();

    // Return the book
    book1.returnBook();
    book1.displayDetails();

    // Try to return it again
    book1.returnBook();

    return 0;
}