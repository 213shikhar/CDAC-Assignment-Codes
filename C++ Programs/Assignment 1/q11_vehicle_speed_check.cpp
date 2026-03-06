/*
11.	A traffic police officer checks vehicle speed:
•	≤ 60 → Safe
•	61–100 → Warning
•	100 → Fine
 */
#include <iostream>
using namespace std;

int main() {
    int speed;
    while (true) {
        cout << "Enter your speed: ";
        cin >> speed;

        if (speed <= 60) {
            cout << "Safe";
        }
        else if (speed>=61 && speed<=100) {
            cout << "Warning";
        }
        else {
            cout << "Fine";
        }
    }
    return 0;
}