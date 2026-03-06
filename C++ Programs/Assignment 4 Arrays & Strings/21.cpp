// 21. Input a sentence and count how many times a particular character occurs.
#include <iostream>
#include <string>
using namespace std;

int countChar(string s, char ch) {
    int count = 0;
    for (char c : s) {
        if (c == ch) count++;
    }
    return count;
}

int main() {
    string str;
    char ch;
    cout << "Enter a sentence: ";
    getline(cin, str);
    cout << "Enter a character: ";
    cin >> ch;
    cout << "Occurrences: " << countChar(str, ch);
    return 0;
}
