// 26. A password system requires at least 8 characters, at least one digit, and at least one special character.
#include <iostream>
#include <string>
using namespace std;

bool isValidPassword(string pw) {
    if (pw.length() < 8) return false;
    bool hasDigit = false, hasSpecial = false;
    for (char c : pw) {
        if (isdigit(c)) hasDigit = true;
        if (!isalnum(c)) hasSpecial = true;
    }
    return hasDigit && hasSpecial;
}

int main() {
    string pw;
    cout << "Enter password: ";
    cin >> pw;
    if (isValidPassword(pw)) cout << "Valid";
    else cout << "Invalid";
    return 0;
}
