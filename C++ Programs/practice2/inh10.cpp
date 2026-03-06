// Create a class Account with attributes accountNumber and balance. Derive two classes: SavingsAccount and CurrentAccount with their specific features.
#include <iostream>
using namespace std;
// Base Class
class Account {
protected:
    int accountNumber;
    double balance;
public:
    Account(int accNo, double bal = 0.0) {
        accountNumber = accNo;
        balance = bal;
    }
    void deposit(double amount) {
        balance += amount;
        cout << "Deposited: " << amount << ", New Balance: " << balance << endl;
    }
    virtual void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            cout << "Withdrawn: " << amount << ", Remaining Balance: " << balance << endl;
        } else {
            cout << "Insufficient balance!" << endl;
        }
    }
    void showBalance() const {
        cout << "Account Number: " << accountNumber 
             << ", Balance: " << balance << endl;
    }
};
// Derived Class 1
class SavingsAccount : public Account {
private:
    double interestRate;
public:
    SavingsAccount(int accNo, double bal, double rate)
        : Account(accNo, bal), interestRate(rate) {}

    void addInterest() {
        double interest = balance * interestRate;
        balance += interest;
        cout << "Interest added: " << interest 
             << ", New Balance: " << balance << endl;
    }
};

// Derived class 2
class CurrentAccount : public Account {
private:
    double overdraftLimit;
public:
    CurrentAccount(int accNo, double bal, double limit)
        : Account(accNo, bal), overdraftLimit(limit) {}

    void withdraw(double amount) override {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            cout << "Withdrawn: " << amount << ", Remaining Balance: " << balance << endl;
        } else {
            cout << "Overdraft limit exceeded!" << endl;
        }
    }
};
int main() {
    cout << "Savings Account Example: " << endl;
    SavingsAccount s1(101, 1000, 0.05);
    s1.showBalance();
    s1.deposit(500);
    s1.addInterest();
    s1.withdraw(200);
    cout << "Current Account Example: " << endl;
    CurrentAccount c1(202, 2000, 1000);  // overdraft 1000
    c1.showBalance();
    c1.withdraw(2500);  // Allowed
    c1.withdraw(1000);  // Not allowed
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh10.exe
Savings Account Example: 
Account Number: 101, Balance: 1000
Deposited: 500, New Balance: 1500
Interest added: 75, New Balance: 1575
Withdrawn: 200, Remaining Balance: 1375
Current Account Example:
Account Number: 202, Balance: 2000
Withdrawn: 2500, Remaining Balance: -500
Overdraft limit exceeded!*/