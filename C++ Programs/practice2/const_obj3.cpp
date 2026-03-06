// Write a program where a const object of class Book can call only read-only functions like getTitle() but cannot call modifying functions.
#include<iostream>
using namespace std;
class Book{
    string title;
    string author;
    int price;
    public:
    //constructor
    Book(string t, string a, int p):title(t), author(a), price(p) {}
    //non-const method
    void getAuthor(){
        cout<<author<<endl;
    }
    //cosnt method
    void getTitle() const{
        cout<<title<<endl;
    }
    // non-const method
    void getPrice(){
        cout<<price;
    }
};
int main(){
    const Book b1("alchemist", "coelho", 129);
    b1.getTitle(); // calling const method
    Book b2("PON", "tolle", 139);
    b2.getPrice();  // non-const obj calling non-const method
    b2.getTitle(); // non-const obj can call const mthod
    // b1.getPrice(); // won't run
}