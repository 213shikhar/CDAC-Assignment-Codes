// A program where a user enters a month number (1–12) and switch prints the number of days in that month.
#include<iostream>
using namespace std;
int main(){
    int m;
    while(true){
        cout << "Enter month (1-12, 0 to exit): ";
        cin >> m;
        if(m==0) break;
        switch(m){
            case 1: case 3: case 5: case 7: case 8: case 10: case 12: cout << "31 days\n"; break;
            case 4: case 6: case 9: case 11: cout << "30 days\n"; break;
            case 2: cout << "28 or 29 days\n"; break;
            default: cout << "Invalid month\n";
        }
    }
    return 0;
}