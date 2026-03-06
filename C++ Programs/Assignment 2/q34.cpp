// A traffic light system where: 1 → Red (Stop), 2 → Yellow (Ready), 3 → Green (Go).
#include<iostream>
using namespace std;
int main(){
    int signal;
    while(true){
        cout << "Enter signal (1-Red, 2-Yellow, 3-Green, 0-Exit): ";
        cin >> signal;
        if(signal==0) break;
        switch(signal){
            case 1: cout << "Stop\n"; break;
            case 2: cout << "Ready\n"; break;
            case 3: cout << "Go\n"; break;
            default: cout << "Invalid\n";
        }
    }
    return 0;
}