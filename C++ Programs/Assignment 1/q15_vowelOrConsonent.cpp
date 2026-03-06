// 15.	Write a program to check whether the entered character is a vowel or consonant.
#include <iostream>
using namespace std;
int main() {
    char c;
    while (1) {
        cout << "\nPlease enter a character: ";
        cin >> c;
        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') {
            cout << "You entered a vowel" << endl;
        }
        else {
            cout << "You entered a consonent";
        }
    }
    return 0;
}