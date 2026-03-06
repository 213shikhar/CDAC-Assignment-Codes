// An electricity board charges: Domestic: ₹5/unit, Commercial: ₹10/unit, Industrial: ₹15/unit.
#include<iostream>
using namespace std;
int main(){
    int choice, units;
    while(true){
        cout << "Select category (1: Domestic, 2: Commercial, 3: Industrial, 4: Exit): ";
        cin >> choice;
        if(choice==4) break;
        cout << "Enter units: ";
        cin >> units;
        switch(choice){
            case 1: cout << "Bill = " << units*5 << "\n"; break;
            case 2: cout << "Bill = " << units*10 << "\n"; break;
            case 3: cout << "Bill = " << units*15 << "\n"; break;
            default: cout << "Invalid category\n";
        }
    }
    return 0;
}
