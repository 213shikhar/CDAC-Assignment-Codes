#include <iostream>
using namespace std;
struct Book {
    char title[50];
    char author[50];
    float price;
};
int main() {
    Book b[5];
    for(int i=0;i<5;i++) {
        cout << "Enter title, author, price: ";
        cin >> b[i].title >> b[i].author >> b[i].price;
    }
    int idx=0;
    for(int i=1;i<5;i++)
        if(b[i].price < b[idx].price) idx=i;
    cout << "Cheapest Book: " << b[idx].title << " by " << b[idx].author << " Price: " << b[idx].price;
    return 0;
}