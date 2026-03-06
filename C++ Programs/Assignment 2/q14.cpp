#include<iostream>
using namespace std;
int main() {
    // 14. Multiplication table of a given number using for loop
    int num;
    char choice = 'y';
    while(choice == 'y' || choice == 'Y') {
        cout << "Enter your favorite number: ";
        cin >> num;

        for(int i=1; i<=10; i++) {
            cout << num << " x " << i << " = " << num*i << endl;
        }

        cout << "Do you want to continue? (y/n): ";
        cin >> choice;
    }
    return 0;
}