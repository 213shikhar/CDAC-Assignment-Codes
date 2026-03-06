#include<iostream>
using namespace std;

class LibraryBook {
private:
    int bookID;
    std::string title;
    std::string author;
    bool availability;

public:
    // Constructor
    LibraryBook(int id, const std::string& bookTitle, const std::string& bookAuthor);

    // Member functions
    void issueBook();
    void returnBook();
    void displayDetails() const;
};
