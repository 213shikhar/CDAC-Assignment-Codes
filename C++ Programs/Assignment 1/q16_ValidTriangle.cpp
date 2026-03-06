// 16.	Write a program to input 3 sides of a triangle and check whether it is valid (sum of two sides > third).
#include <iostream>
using namespace std;

int main() {
    int a;
    int b;
    int c;
    while (true) {
        cout << "Please enter a side (a): ";
        cin >> a;
        cout << "Please enter a side (b): ";
        cin >> b;
        cout << "Please enter a side (c): ";
        cin >> c;

        if ((a+b>c) && (a+c>b) && (b+c>a)) {
            cout << "Valid Triangle";
        }
        else {
            cout << "Invalid Triangle";
        }
    }
    return 0;
}