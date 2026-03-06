/*13.	An electricity board charges:
•	First 100 units → ₹5/unit
•	Next 100 units → ₹7/unit
•	Above 200 units → ₹10/unit
Write a program to calculate bill.*/

#include <iostream>
using namespace std;

int main() {
    int units;
    int bill;
    while (1) {
        cout << "\nEnter your units: ";
        cin >> units;
        if (units>0 && units<=100) {
            bill = units*5;
        }
        else if (units>=100 && units<=200) {
            bill = units*7;
        }
        else {
            bill = units*10;
        }
        cout << "Your bill is: " << bill << endl;
    }
    return 0;
}
