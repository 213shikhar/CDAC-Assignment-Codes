// 6.	A shopkeeper gives 10% discount if the purchase amount > 500, otherwise no discount.
#include <iostream>
using namespace std;

int main() {
    int price;
    int newPrice;
    while (true) {
        cout << "Enter your price: ";
        cin >> price;
        if (price > 500) {
            newPrice = price - price*0.10;
            cout << "10% discount. Your new price: " << newPrice << endl;
        }
        else {
            cout << "No Discount. Your Price is: " << price << endl;
        }
    }
    return 0;
}