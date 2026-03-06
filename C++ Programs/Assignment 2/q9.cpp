#include<iostream>
using namespace std;
int main() {
    int age;
    char choice = 'y';
    while(choice == 'y' || choice == 'Y') {
        cout << "Enter age: ";
        cin >> age;

        int fee = 1000;
        if(age < 18) {
            fee -= fee * 0.20;
        }

        cout << "Final Fee: " << fee << endl;

        cout << "Do you want to continue? (y/n): ";
        cin >> choice;
    }
    return 0;
}