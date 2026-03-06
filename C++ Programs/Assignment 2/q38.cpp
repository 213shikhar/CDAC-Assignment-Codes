// A weather app where user selects season number: 1 → Summer, 2 → Rainy, 3 → Winter, 4 → Spring. Switch prints activities suitable for that season.
#include<iostream>
using namespace std;
int main(){
    int s;
    while(true){
        cout << "Enter season (1-Summer 2-Rainy 3-Winter 4-Spring 0-Exit): ";
        cin >> s;
        if(s==0) break;
        switch(s){
            case 1: cout << "Go to beach\n"; break;
            case 2: cout << "Enjoy rain\n"; break;
            case 3: cout << "Drink hot coffee\n"; break;
            case 4: cout << "See flowers\n"; break;
            default: cout << "Invalid\n";
        }
    }
    return 0;
}