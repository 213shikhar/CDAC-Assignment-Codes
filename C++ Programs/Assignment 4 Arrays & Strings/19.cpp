// 19. Input two strings and check whether they are equal or not.
#include <iostream>
#include <string>
using namespace std;

bool areEqual(string s1, string s2) {
    return s1 == s2;
}

int main() {
    string a, b;
    cout << "Enter first string: ";
    cin >> a;
    cout << "Enter second string: ";
    cin >> b;
    if (areEqual(a, b))
        cout << "Equal";
    else
        cout << "Not Equal";
    return 0;
}
