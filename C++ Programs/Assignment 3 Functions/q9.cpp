#include<iostream>
using namespace std;

int gcd(int a, int b) {
    while (b != 0) {
        int temp = b;
        b = a % b;
        a = temp;
    }
    return a;
}

int main() {
    int a, b;
    char cont;
    while (true) {
        cout << "Enter two numbers: ";
        cin >> a >> b;
        cout << "GCD = " << gcd(a, b) << endl;
        cout << "Check again? (y/n): ";
        cin >> cont;
        if (cont == 'n') break;
    }
    return 0;
}
