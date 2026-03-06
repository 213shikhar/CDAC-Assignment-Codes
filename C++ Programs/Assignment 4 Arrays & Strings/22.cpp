// 22. Input a string and replace all spaces with -.
#include <iostream>
#include <string>
using namespace std;

string replaceSpaces(string s) {
    for (char &c : s) {
        if (c == ' ') c = '-';
    }
    return s;
}

int main() {
    string str;
    cout << "Enter a string: ";
    getline(cin, str);
    cout << "Modified: " << replaceSpaces(str);
    return 0;
}
