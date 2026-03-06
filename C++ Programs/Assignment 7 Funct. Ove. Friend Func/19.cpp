// Create two classes Account and Loan. Use a friend function to check whether the account balance is sufficient for loan eligibility.
#include <iostream>
using namespace std;

class Loan;
class Account {
    string accHolder;
    float balance;

public:
    // constructor
    Account(string name, float bal) {
        accHolder = name;
        balance = bal;
    }

    // friend function
    friend void checkEligibility(Account a, Loan l);
};

class Loan {
    float loanAmount;

public:
    Loan(float amount) {
        loanAmount = amount;
    }

    // Declare friend function
    friend void checkEligibility(Account a, Loan l);
};

// Friend function definition
void checkEligibility(Account a, Loan l) {
    cout << "Checking loan eligibility for account holder..." << endl;
    if (a.balance >= l.loanAmount) {
        cout << "Eligible for Loan" << endl;
    } else {
        cout << "Not Eligible for Loan" << endl;
    }
}

int main() {
    Account acc1("Shikhar", 50000);
    Account acc2("Ram", 20000);

    Loan loan1(10000);
    Loan loan2(30000);

    checkEligibility(acc1, loan1);  
    checkEligibility(acc2, loan2);  

    return 0;
}
