// 20. Write a program to count the number of words in a given string.
#include <iostream>
#include <sstream>
#include <string>
using namespace std;

int countWords(string s) {
    stringstream ss(s);
    string word;
    int count = 0;
    while (ss >> word) count++;
    return count;
}

int main() {
    string str;
    cout << "Enter a sentence: ";
    getline(cin, str);
    cout << "Words: " << countWords(str);
    return 0;
}
