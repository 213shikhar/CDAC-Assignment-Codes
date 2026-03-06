// 15. Write a program to find the length of a string without using built-in functions.
#include <iostream>
#include <string>
using namespace std;

int stringLength(string s) {
    int count = 0;
    for (char c : s)    // for each
        count++;
    return count;
}

int main() {
    string str;
    cout << "Enter a string: ";
    cin >> str;
    cout << "Length: " << stringLength(str);
    return 0;
}