// 17.	Write a program to check if a number is a palindrome (e.g., 121, 1331).
#include <iostream>
using namespace std;

int main() {
    int n;
    int original;
    int reversed = 0;
    int digit;
    while (true) {
        cout << "\nPlease enter a number: ";
        cin >> n;
        original = n;
        while (n > 0) {
            reversed = reversed * 10 + n % 10;
            n = n / 10;
        }
        if (original == reversed) {
            cout << "Palindrome" << endl;
        }
        else {
            cout << "Not palindrome" << endl;
        }
    }
    return 0;

}