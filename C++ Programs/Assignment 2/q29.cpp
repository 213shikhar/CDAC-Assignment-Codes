// A student enters a number 1–7. Use a switch to print the day of the week.
#include<iostream>
using namespace std;
int main(){
    int d;
    while(true){
        cout << "Enter day number (1-7, 0 to exit): ";
        cin >> d;
        if(d==0) break;
        switch(d){
            case 1: cout << "Monday\n"; break;
            case 2: cout << "Tuesday\n"; break;
            case 3: cout << "Wednesday\n"; break;
            case 4: cout << "Thursday\n"; break;
            case 5: cout << "Friday\n"; break;
            case 6: cout << "Saturday\n"; break;
            case 7: cout << "Sunday\n"; break;
            default: cout << "Invalid\n";
        }
    }
    return 0;
}