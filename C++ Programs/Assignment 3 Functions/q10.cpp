#include<iostream>
#include<string>
#include<cctype>
using namespace std;

string toUpperCase(string s) {
    for (char &c : s) c = toupper(c);
    return s;
}

int main() {
    string str;
    char cont;
    while (true) {
        cout << "Enter string: ";
        cin >> str;
        cout << "Uppercase: " << toUpperCase(str) << endl;
        cout << "Another? (y/n): ";
        cin >> cont;
        if (cont == 'n') break;
    }
    return 0;
}
