#include<iostream>
using namespace std;
int main() {
    string password;
    string correct = "pass123";

    while(true) {
        cout << "Enter password: ";
        cin >> password;

        if(password == correct) {
            cout << "Access Granted!" << endl;
            break;
        } else {
            cout << "Incorrect Password. Try again." << endl;
        }
    }
    return 0;
}