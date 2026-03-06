#include<iostream>
using namespace std;
int main() {
    int bill;
    char choice = 'y';
    while(choice == 'y' || choice == 'Y') {
        cout << "Enter bill number: ";
        cin >> bill;

        if(bill % 3 == 0 && bill % 5 == 0) {
            cout << "Lucky Coupon!" << endl;
        } else {
            cout << "Not a Lucky Coupon!" << endl;
        }

        cout << "Do you want to continue? (y/n): ";
        cin >> choice;
    }
    return 0;
}
