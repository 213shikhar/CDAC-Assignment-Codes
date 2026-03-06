#include<iostream>
using namespace std;
int main() {
    int km;
    char choice = 'y';
    while(choice == 'y' || choice == 'Y') {
        cout << "Enter distance travelled (in km): ";
        cin >> km;

        int fare = 50;
        if(km <= 5) {
            fare += km * 10;
        } else {
            fare += 5 * 10 + (km - 5) * 8;
        }

        cout << "Total Fare: " << fare << endl;

        cout << "Do you want to continue? (y/n): ";
        cin >> choice;
    }
    return 0;
}
