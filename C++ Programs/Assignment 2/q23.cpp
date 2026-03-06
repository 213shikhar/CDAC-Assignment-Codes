#include<iostream>
using namespace std;
int main() {
    double principal, rate;
    int years;
    cout << "Enter principal: ";
    cin >> principal;
    cout << "Enter rate (%): ";
    cin >> rate;
    cout << "Enter number of years: ";
    cin >> years;

    double amount = principal;
    for(int i=1; i<=years; i++) {
        amount += amount * (rate/100);
    }
    cout << "Final Amount: " << amount << endl;
    return 0;
}