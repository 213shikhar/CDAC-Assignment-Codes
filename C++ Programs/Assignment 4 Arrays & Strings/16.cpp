// 16. Input a string and convert all lowercase letters to uppercase.
#include <iostream>
#include <string>
using namespace std;

string toUppercase(string s) {
    for (char &ch : s) {
        if (ch >= 'a' && ch <= 'z')
            ch -= 32;
    }
    return s;
}

int main() {
    string str;
    cout << "Enter a string: ";
    getline(cin, str);
    cout << "Uppercase: " << toUppercase(str);
    return 0;
}
