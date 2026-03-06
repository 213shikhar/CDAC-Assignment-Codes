#include<iostream>
using namespace std;
int main() {
    // 15. Sum of digits of bill number using while loop
    int bill, sum;
    char choice = 'y';
    while(choice == 'y' || choice == 'Y') {
        cout << "Enter bill number: ";
        cin >> bill;

        sum = 0;
        int temp = bill;
        while(temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }
        cout << "Sum of digits: " << sum << endl;

        cout << "Do you want to continue? (y/n): ";
        cin >> choice;
    }
    return 0;
}