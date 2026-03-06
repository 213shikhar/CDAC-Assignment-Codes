// A student’s roll number is even → goes to section A, if odd → section B. Use the modulus operator.
#include <iostream>
using namespace std;

int main() {
    int roll;
    while(1) {
        cout << "\nEnter roll number: ";
        cin >> roll;

        if (roll%2==0) {
            cout<<"Section A";
        }
        else {
            cout<<"Section B";
        }
        cout<<endl;
        cout<<endl;
    }

    return 0;
}