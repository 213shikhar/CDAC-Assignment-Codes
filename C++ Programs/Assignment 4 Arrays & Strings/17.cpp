// 17. Write a program to reverse a string without using built-in functions.
#include <iostream>
#include <string>
using namespace std;

string reverseString(string s) {
    string rev = "";
    for (int i = s.length() - 1; i >= 0; i--)
        rev += s[i];
    return rev;
}

int main() {
    string str;
    cout << "Enter a string: ";
    cin >> str;
    cout << "Reversed: " << reverseString(str);
    return 0;
}
