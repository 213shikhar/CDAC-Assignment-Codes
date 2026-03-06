#include<iostream>
using namespace std;
int main() {
    // 24. Movie hall seat allocation using nested loops
    for(int row=1; row<=30; row++) {
        for(int seat=1; seat<=10; seat++) {
            cout << "Row " << row << " Seat " << seat << " allocated." << endl;
        }
    }
    cout << "All seats allocated." << endl;
    return 0;
}