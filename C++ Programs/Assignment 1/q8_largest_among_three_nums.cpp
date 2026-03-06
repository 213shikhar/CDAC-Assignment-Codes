// 8.	A program to input three numbers and find the largest among them using nested if-else.
#include <iostream>
using namespace std;
int main() {
    int a;
    int b;
    int c;
    while (true) {
        cout << "Enter a number (a): ";
        cin >> a;
        cout << "Enter a number (b): ";
        cin >> b;
        cout << "Enter a number (c): ";
        cin >> c;

        if(a>b && a>c) {
            cout << "a is greater than b and c" << endl;
        }
        else if(b>a && b>c) {
            cout << "b is greater than a and c" << endl;
        }
        else {
            cout << "c is greater than a and b";
        }
    }
    return 0;
}