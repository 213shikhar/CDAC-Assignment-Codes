// A railway booking system: 1 → Sleeper, 2 → AC, 3 → General, 4 → Exit. Use switch to display ticket type.
#include<iostream>
using namespace std;
int main(){
    int choice;
    while(true){
        cout << "1.Sleeper 2.AC 3.General 4.Exit: ";
        cin >> choice;
        switch(choice){
            case 1: cout << "Sleeper Ticket\n"; break;
            case 2: cout << "AC Ticket\n"; break;
            case 3: cout << "General Ticket\n"; break;
            case 4: return 0;
            default: cout << "Invalid\n";
        }
    }
    return 0;
}