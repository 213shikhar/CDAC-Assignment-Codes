// 14.	A cinema hall gives student discount (20%) if age < 18, otherwise charges full ticket price.
#include <iostream>
using namespace std;

int main() {
    int age;
    int price = 200;
    while (1) {
        cout << "Enter your age: ";
        cin >> age;
        if (age < 18) {
            price -= 0.20 * price;
            cout << "Your discounted price is: " << price << endl;
        }
        else {
            cout << "No Discount. Price: " << price << endl;
        }
    }
    return 0;
}