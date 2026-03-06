// 13. Write a program to input a string and count the number of vowels and consonants.
#include <iostream>
#include <string>
using namespace std;

int countVowels(string s) {
    int v = 0;
    string vowels = "aeiouAEIOU";
    for (char ch : s) {
        if (isalpha(ch) && vowels.find(ch) != string::npos)
            v++;
    }
    return v;
}

int countConsonants(string s) {
    int c = 0;
    string vowels = "aeiouAEIOU";
    for (char ch : s) {
        if (isalpha(ch) && vowels.find(ch) == string::npos)
            c++;
    }
    return c;
}

int main() {
    string str;
    cout << "Enter a string: ";
    getline(cin, str);
    cout << "Vowels: " << countVowels(str) << ", Consonants: " << countConsonants(str);
    return 0;
}
