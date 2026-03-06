#include<iostream>
#include<cmath>
using namespace std;

bool isArmstrong(int n) {
    int sum = 0, temp = n, digits = 0;
    while (temp) {
        digits++;
        temp /= 10;
    }
    temp = n;
    while (temp) {
        int d = temp % 10;
        sum += pow(d, digits);
        temp /= 10;
    }
    return sum == n;
}

int main() {
    int n;
    char cont;
    while (true) {
        cout << "Enter number: ";
        cin >> n;
        if (isArmstrong(n)) cout << "Armstrong number." << endl;
        else cout << "Not Armstrong." << endl;
        cout << "Check another? (y/n): ";
        cin >> cont;
        if (cont == 'n') break;
    }
    return 0;
}