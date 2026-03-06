// THIS IS THE CLASS DECLARATION: BANK ACCOUNT
#include <string>
using namespace std;

class BankAccount {
private:
    int accountNumber;
    string name;
    double balance;

public:
    // Constructor to initialize a new account
    BankAccount(int accNum, string customerName, double initialBalance);

    // Member function to deposit money
    void deposit(double amount);

    // Member function to withdraw money
    void withdraw(double amount);

    // Member function to display account details
    void display();
};