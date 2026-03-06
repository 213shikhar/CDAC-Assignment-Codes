// A currency converter: user enters choice 1 → USD to INR, 2 → INR to USD, 3 → INR to Euro, 4 → Exit. Use switch for conversion.
#include<iostream>
using namespace std;
int main(){
    int choice;
    double amt;
    while(true){
        cout << "1.USD->INR 2.INR->USD 3.INR->Euro 4.Exit: ";
        cin >> choice;
        if(choice==4) break;
        cout << "Enter amount: "; cin >> amt;
        switch(choice){
            case 1: cout << amt*83 << " INR\n"; break;
            case 2: cout << amt/83 << " USD\n"; break;
            case 3: cout << amt/90 << " Euro\n"; break;
            default: cout << "Invalid\n";
        }
    }
    return 0;
}