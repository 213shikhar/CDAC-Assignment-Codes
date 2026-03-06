#include <iostream>
#include <string.h>
using namespace std;
struct Library {
    int id;
    char title[50];
    bool issued;
};
void issueBook(Library &b){ b.issued=true; }
void returnBook(Library &b){ b.issued=false; }
int main() {
    Library b1={1,"C++",false};
    issueBook(b1);
    cout << b1.title << " issued? " << b1.issued;
    returnBook(b1);
    cout << "\nAfter return: " << b1.issued;
    return 0;
}