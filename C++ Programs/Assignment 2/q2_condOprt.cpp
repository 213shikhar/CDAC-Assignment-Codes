/*
A mobile recharge company gives a discount:
If recharge amount > 500, 20% discount.
If 200 ≤ amount ≤ 500, 10% discount.
Otherwise, no discount.
 Use conditional operators to compute the final amount.
 */
#include <iostream>
using namespace std;
int main() {
    int r;
    while (true) {
        cout << "\nEnter the amount: ";
        cin >> r;
        int finalAmnt = r > 500 ? r -= r*0.20 :
                        (r>=200 && r<=500) ? r -= r*0.10 :
                        r;
        cout << "Your reacharge amount is: "<<finalAmnt;
        cout << endl;
        cout << endl;
    }
    return 0;
}