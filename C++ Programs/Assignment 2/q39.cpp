// A program where user enters a grade (A–F) and switch displays remarks (Excellent, Good, Average, Fail).
#include<iostream>
using namespace std;
int main(){
    char g;
    while(true){
        cout << "Enter grade (A-F, X to exit): ";
        cin >> g;
        if(g=='X') break;
        switch(g){
            case 'A': cout << "Excellent\n"; break;
            case 'B': cout << "Good\n"; break;
            case 'C': cout << "Average\n"; break;
            case 'D': case 'E': case 'F': cout << "Fail\n"; break;
            default: cout << "Invalid\n";
        }
    }
    return 0;
}