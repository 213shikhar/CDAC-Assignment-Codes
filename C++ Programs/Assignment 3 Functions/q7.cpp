#include<iostream>
#include<cmath>
using namespace std;

double compoundInterest(double P, double R, double T) {
    return P * pow((1 + R/100.0), T) - P;
}

void displayResult(double P, double R, double T) {
    cout << "Compound Interest = " << compoundInterest(P, R, T) << endl;
}

int main() {
    double P, R, T;
    char cont;
    while (true) {
        cout << "Enter Principal, Rate, Time: ";
        cin >> P >> R >> T;
        displayResult(P, R, T);
        cout << "Another calculation? (y/n): ";
        cin >> cont;
        if (cont == 'n') break;
    }
    return 0;
}
