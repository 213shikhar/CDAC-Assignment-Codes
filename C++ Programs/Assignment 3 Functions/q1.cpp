#include<iostream>
using namespace std;

// Function to check prime
bool isPrime(int n) {
    if (n <= 1) return false;
    for (int i = 2; i * i <= n; i++) {
        if (n % i == 0) return false;
    }
    return true;
}

int main() {
    int n;
    char choice;
    while (true) {
        cout << "Enter a number: ";
        cin >> n;
        if (isPrime(n))
            cout << n << " is Prime." << endl;
        else
            cout << n << " is Not Prime." << endl;
        cout << "Check another? (y/n): ";
        cin >> choice;
        if (choice == 'n') break;
    }
    return 0;
}
