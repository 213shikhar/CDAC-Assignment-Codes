// 18. Input two strings and concatenate them.
#include <iostream>
#include <string>
using namespace std;

string concatenate(string s1, string s2) {
    return s1 + s2;
}

int main() {
    string a, b;
    cout << "Enter first string: ";
    cin >> a;
    cout << "Enter second string: ";
    cin >> b;
    cout << "Concatenated: " << concatenate(a, b);
    return 0;
}
