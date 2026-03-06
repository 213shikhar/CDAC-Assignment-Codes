// 9.	Write a program to check if a year is leap year or not.

#include <iostream>
using namespace std;
int main() {
    int y;
    while (true) {
        cout << "\nEnter year: ";
        cin >> y;

        if (y % 4 == 0) {
            cout << "Year is a leap year";
        }
        else {
            cout << "Year is not a leap year";
        }
    }
    return 0;
}