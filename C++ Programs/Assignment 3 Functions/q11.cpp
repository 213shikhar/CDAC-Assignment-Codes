#include<iostream>
using namespace std;

int sumDigits(int n) {
    int sum = 0;
    while (n) {
        sum += n % 10;
        n /= 10;
    }
    return sum;
}

int main() {
    int n;
    char cont;
    while (true) {
        cout << "Enter number: ";
        cin >> n;
        cout << "Sum of digits = " << sumDigits(n) << endl;
        cout << "Another? (y/n): ";
        cin >> cont;
        if (cont == 'n') break;
    }
    return 0;
}
