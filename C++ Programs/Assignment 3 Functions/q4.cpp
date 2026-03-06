#include<iostream>
#include<string>
using namespace std;

bool isPalindrome(string s) {
    int i = 0, j = s.size() - 1;
    while (i < j) {
        if (s[i] != s[j]) return false;
        i++; j--;
    }
    return true;
}

int main() {
    string str;
    char cont;
    while (true) {
        cout << "Enter a string: ";
        cin >> str;
        if (isPalindrome(str))
            cout << str << " is Palindrome." << endl;
        else
            cout << str << " is Not Palindrome." << endl;
        cout << "Check another? (y/n): ";
        cin >> cont;
        if (cont == 'n') break;
    }
    return 0;
}
