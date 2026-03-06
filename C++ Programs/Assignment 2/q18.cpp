#include<iostream>
using namespace std;
int main() {
    int days, fine;
    char choice = 'y';
    while(choice == 'y' || choice == 'Y') {
        cout << "Enter number of late days: ";
        cin >> days;

        if(days <= 5) {
            fine = days * 2;
        } else if(days <= 10) {
            fine = 5 * 2 + (days - 5) * 3;
        } else {
            fine = 5 * 2 + 5 * 3 + (days - 10) * 5;
        }
        cout << "Late Fine: ₹" << fine << endl;

        cout << "Do you want to continue? (y/n): ";
        cin >> choice;
    }
    return 0;
}