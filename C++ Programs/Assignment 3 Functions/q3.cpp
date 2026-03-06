#include<iostream>
using namespace std;

double simpleInterest(double P, double R, double T) {
    return (P * R * T) / 100.0;
}

int main() {
    double P, R, T;
    char cont;
    while (true) {
        cout << "Enter Principal, Rate, Time: ";
        cin >> P >> R >> T;
        cout << "Simple Interest = " << simpleInterest(P, R, T) << endl;
        cout << "Another customer? (y/n): ";
        cin >> cont;
        if (cont == 'n') break;
    }
    return 0;
}
