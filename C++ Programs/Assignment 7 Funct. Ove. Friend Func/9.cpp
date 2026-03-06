#include <iostream>
#include <string>
using namespace std;
class Book {
private:
    string title;
    string author;
public:
    // Constructor
    Book(const string& t, const string& a) : title(t), author(a) {}
    string getTitle() const {
        return this->title;
    }
    // Another read-only (const) member function
    void display() const {
        cout << "Title: " << this->title << endl;
        cout << "Author: " << this->author << endl;
    }
    // A modifying (non-const) member function
    void setTitle(const string& newTitle) {
        this->title = newTitle;
        cout << "Title has been updated." << endl;
    }
};
int main() {
    // Create a const object of the Book class
    const Book myBook("The Lord of the Rings", "J.R.R. Tolkien");
    // Calling a read-only (const) function is allowed
    cout << "Book title is: " << myBook.getTitle() << endl;
    // Calling another const function is also allowed
    myBook.display();
    Book anotherBook("1984", "George Orwell");
    anotherBook.display();
    // Calling a modifying function on a non-const object is allowed
    anotherBook.setTitle("Animal Farm");
    anotherBook.display();
    return 0;
}