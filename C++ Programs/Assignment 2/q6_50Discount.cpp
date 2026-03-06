// A shopkeeper gives a flat ₹50 discount if bill > 1000, else no discount. Use conditional operators.
#include <iostream>
using namespace std;
int main() {
    int bill;
    while(1) {
        cout<<"\nEnter Amount: ";
        cin>>bill;

        int toPay = bill>1000?bill-50:bill;
        cout<<"Your bill is: "<<toPay;
    }
    return 0;
}