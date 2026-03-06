/*18.	A banking app checks:
•	If balance < 1000 → Low balance warning
•	If balance ≥ 1000 and < 5000 → Normal balance
•	If balance ≥ 5000 → High balance
*/
#include <iostream>
using namespace std;
int main() {
    int balance;
    while (true) {
        cout << "\nPlease enter balance: ";
        cin >> balance;
        if (balance < 1000) {
            cout << "Low Balance!";
        }
        else if (balance >= 1000 && balance < 5000) {
            cout << "Normal Balance!";
        }
        else {
            cout << "High Balance!";
        }
    }
    return 0;
}