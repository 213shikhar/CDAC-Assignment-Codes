#include <iostream>
#include <string>

using namespace std;

class Library {
private:
    string personName;
    string bookTitle;
    bool hasBook;

    // static member-> common for all objects
    static int totalIssuedBooks;

public:
    // Constructor
    Library(string name = "", string title = "") {
        personName = name;
        bookTitle = title;
        hasBook = false;
    }

    // Function overloading
    void issueBook(const string &title) {
        if (!hasBook) {
            bookTitle = title;
            hasBook = true;
            totalIssuedBooks++;
            cout << "Book \"" << bookTitle << "\" issued successfully.\n";
        } else {
            cout << personName << " already has a book issued!\n";
        }
    }

    void issueBook(const string &title, const string &name) {
        if (!hasBook) {
            personName = name;
            bookTitle = title;
            hasBook = true;
            totalIssuedBooks++;
            cout << personName << " issued \"" << bookTitle << "\" successfully.\n";
        } else {
            cout << personName << " already has a book issued!\n";
        }
    }

    // Return book
    void returnBook() {
        if (hasBook) {
            cout << personName << " returned \"" << bookTitle << "\".\n";
            hasBook = false;
            totalIssuedBooks--;
            bookTitle = "";
        } else {
            cout << personName << " has no book to return!\n";
        }
    }

    // const function -> can be called by const objects
    void showStatus() const {
        if (hasBook) {
            cout << personName << " currently has \"" << bookTitle << "\".\n";
        } else {
            cout << personName << " has no book issued.\n";
        }
    }

    // static method
    static void showTotalIssued() {
        cout << "Total books currently issued: " << totalIssuedBooks << endl;
    }
};

// Initialize static member
int Library::totalIssuedBooks = 0;

int main() {

    Library l1, l2;
    
    // Using overloaded methods
    l1.issueBook("C++", "Shikhar");
    l2.issueBook("Data Structures", "Mohit");
    l2.issueBook("DBMS", "Rohit");
    cout<<endl;
    
    // Show status using const object
    const Library l3("Rekha", "");  
    l1.showStatus();
    l2.showStatus();
    l3.showStatus();   // l3 is const
    cout<<endl;
    
    // Static function call
    Library::showTotalIssued();
    cout<<endl;
    
    // Returning books
    l1.returnBook();
    cout<<endl;

    Library::showTotalIssued();
    cout<<endl;
    return 0;
}
