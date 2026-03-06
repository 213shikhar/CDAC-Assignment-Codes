// 12.	ATM withdrawal: If amount ≤ balance → “Transaction Successful”, else → “Insufficient Balance”.
#include <iostream>
using namespace std;
int main() {
    int amount;
    int balance;
    while (1) {
        cout << "\nEnter the amount: ";
        cin >> amount;
        cout << "Enter the balance: ";
        cin >> balance;

        if (amount <= balance) {
            cout << "Transaction Successful!";
        }
        else {
            cout << "Insufficient Balance!";
        }
    }
    return 0;
}