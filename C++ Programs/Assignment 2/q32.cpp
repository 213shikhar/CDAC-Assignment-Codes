// A grading system where user enters marks and a switch decides grade: 90–100 → A, 75–89 → B, 50–74 → C, <50 → Fail.
#include<iostream>
using namespace std;
int main(){
    int marks;
    while(true){
        cout << "Enter marks (-1 to exit): ";
        cin >> marks;
        if(marks==-1) break;
        switch(marks/10){
            case 10:
            case 9: cout << "Grade A\n"; break;
            case 8:
            case 7: cout << "Grade B\n"; break;
            case 6:
            case 5: cout << "Grade C\n"; break;
            default: cout << "Fail\n";
        }
    }
    return 0;
}