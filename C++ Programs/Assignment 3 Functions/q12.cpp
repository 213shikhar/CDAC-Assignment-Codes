#include<iostream>
using namespace std;

bool isLeap(int y) {
    return (y % 400 == 0) || (y % 4 == 0 && y % 100 != 0);
}

int main() {
    int y;
    char cont;
    while (true) {
        cout << "Enter year: ";
        cin >> y;
        if (isLeap(y)) cout << "Leap Year" << endl;
        else cout << "Not Leap Year" << endl;
        cout << "Another? (y/n): ";
        cin >> cont;
        if (cont == 'n') break;
    }
    return 0;
}
