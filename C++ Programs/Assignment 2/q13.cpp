#include<iostream>
using namespace std;
int main() {
    int num;
    char choice = 'y';
    while(choice == 'y' || choice == 'Y') {
        cout << "Enter a number: ";
        cin >> num;

        if(num & 1) {
            cout << "Odd Number" << endl;
        } else {
            cout << "Even Number" << endl;
        }

        cout << "Do you want to continue? (y/n): ";
        cin >> choice;
    }
    return 0;
