// An ATM system where user selects: 1 → Withdraw, 2 → Deposit, 3 → Balance Enquiry, 4 → Exit. Use switch to display the operation.
#include<iostream>
using namespace std;
int main(){
    int choice;
    double balance=1000, amt;
    while(true){
        cout << "1.Withdraw 2.Deposit 3.Balance 4.Exit: ";
        cin >> choice;
        switch(choice){
            case 1: cout << "Enter amount: "; cin >> amt; if(amt<=balance){ balance-=amt; cout << "Withdrawn. Balance="<<balance<<"\n";} else cout<<"Insufficient funds\n"; break;
            case 2: cout << "Enter amount: "; cin >> amt; balance+=amt; cout << "Deposited. Balance="<<balance<<"\n"; break;
            case 3: cout << "Balance="<<balance<<"\n"; break;
            case 4: return 0;
            default: cout << "Invalid choice\n";
        }
    }
    return 0;
}