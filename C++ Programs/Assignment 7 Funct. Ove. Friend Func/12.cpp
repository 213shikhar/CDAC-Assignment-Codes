// Create a class Bank with a static data member interestRate. Write functions to set and display interest rate. Show that it is shared among all objects.

#include <iostream>
using namespace std;

class Bank {
    // Static data member - shared by all objects of the class
    static float interestRate;

public:
    // Function to set interest rate
    static void setInterestRate(float rate) {
        interestRate = rate;
    }

    // Function to display interest rate
    void displayInterestRate() {
        cout << "Current Interest Rate: " << interestRate << "%" << endl;
    }
};

// Define and initialize the static member outside the class
float Bank::interestRate = 0.0;

int main() {
    Bank b1, b2, b3;

    // Initially interest rate is 0
    cout << "Initially: " << endl;
    b1.displayInterestRate();
    b2.displayInterestRate();
    b3.displayInterestRate();

    // Set interest rate using one object
    cout << "\nSetting interest rate to 5.5% using b1..." << endl;
    b1.setInterestRate(5.5);

    // Display interest rate using all objects
    cout << "\nAfter setting interest rate:" << endl;
    b1.displayInterestRate();
    b2.displayInterestRate();
    b3.displayInterestRate();

    // Set interest rate using class name
    cout << "\nSetting interest rate to 6.75% using class name..." << endl;
    Bank::setInterestRate(6.75);

    cout << "\nFinal Interest Rate seen by all objects:" << endl;
    b1.displayInterestRate();
    b2.displayInterestRate();
    b3.displayInterestRate();

    return 0;
}
