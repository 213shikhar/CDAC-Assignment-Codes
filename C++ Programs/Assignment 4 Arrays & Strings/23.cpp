// 23. A library wants to store book titles. Write a program to search for a book by its title.
#include <iostream>
#include <vector>
#include <string>
using namespace std;

bool searchBook(vector<string> books, string title) {
    for (string b : books) {
        if (b == title) return true;
    }
    return false;
}

int main() {
    vector<string> books = {"Origins", "Power of Now", "Hyperfocus"};
    string title;
    cout << "Enter title: ";
    getline(cin, title);
    if (searchBook(books, title)) cout << "Found";
    else cout << "Not Found";
    return 0;
}
