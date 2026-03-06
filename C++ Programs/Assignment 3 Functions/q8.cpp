#include<iostream>
using namespace std;

int findMax(int a, int b, int c) {
    return (a > b && a > c) ? a : (b > c ? b : c);
}

int main() {
    int a, b, c;
    char cont;
    while (true) {
        cout << "Enter 3 numbers: ";
        cin >> a >> b >> c;
        cout << "Max = " << findMax(a, b, c) << endl;
        cout << "Check again? (y/n): ";
        cin >> cont;
        if (cont == 'n') break;
    }
    return 0;
}
