// A class Library maintains static member totalBooks. Write a function to update whenever a book is issued or returned.
#include <iostream>
using namespace std;

class Library {
    // Static data member shared across all objects
    static int totalBooks;

public:
    // Static function to set initial total books
    static void setTotalBooks(int count) {
        totalBooks = count;
    }

    // Static function to issue a book
    static void issueBook() {
        if (totalBooks > 0) {
            totalBooks--;
            cout << "Book issued successfully. Remaining books: " << totalBooks << endl;
        } else {
            cout << "No books available to issue!" << endl;
        }
    }

    // Static function to return a book
    static void returnBook() {
        totalBooks++;
        cout << "Book returned successfully. Total books now: " << totalBooks << endl;
    }

    // Static function to display total books
    static void showTotalBooks() {
        cout << "Total Books in Library: " << totalBooks << endl;
    }
};

// Initialize static member
int Library::totalBooks = 0;

int main() {
    // Set initial number of books
    Library::setTotalBooks(5);

    Library::showTotalBooks();

    Library::issueBook();
    Library::issueBook();

    // Return a book
    Library::returnBook();

    // Try issuing more than available
    Library::issueBook();
    Library::issueBook();
    Library::issueBook();
    Library::issueBook(); // should show no books available

    Library::showTotalBooks();

    return 0;
}