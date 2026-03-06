#include<iostream>
using namespace std;
int main() {
    for(int seat=1; seat<=40; seat++) {
        cout << "Seat " << seat << " allocated." << endl;
    }
    cout << "Bus is full." << endl;
    return 0;
}