#include<iostream>
using namespace std;
int main() {
    // 16. Parking system charges calculation using loop
    int hours, charges;
    char choice = 'y';
    while(choice == 'y' || choice == 'Y') {
        cout << "Enter parking hours: ";
        cin >> hours;

        if(hours <= 2) {
            charges = 20;
        } else {
            charges = 20 + (hours - 2) * 10;
        }
        cout << "Parking Charges: ₹" << charges << endl;

        cout << "Do you want to continue? (y/n): ";
        cin >> choice;
    }
    return 0;
}