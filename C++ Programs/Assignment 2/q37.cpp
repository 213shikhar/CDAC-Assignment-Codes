// Write a program to simulate a basic music player where choices are: Play, Pause, Next, Previous, Exit.
#include<iostream>
using namespace std;
int main(){
    int choice;
    while(true){
        cout << "1.Play 2.Pause 3.Next 4.Previous 5.Exit: ";
        cin >> choice;
        switch(choice){
            case 1: cout << "Playing\n"; break;
            case 2: cout << "Paused\n"; break;
            case 3: cout << "Next Song\n"; break;
            case 4: cout << "Previous Song\n"; break;
            case 5: return 0;
            default: cout << "Invalid\n";
        }
    }
    return 0;
}