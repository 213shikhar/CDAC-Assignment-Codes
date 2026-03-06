// Store daily temperatures of 7 days and display the hottest and coldest day.
#include <iostream>
using namespace std;

void showTemp(int t[]) {
    int l = t[0];
    int h = t[0];
    for (int i = 1; i < 7; i++) {
        if (t[i]<l) {
            l = t[i];
        }
        if (t[i]>h) {
            h = t[i];
        }
    }
    cout<<"Coldest: " << l << endl;
    cout<<"Hotest: " << h << endl;
}

int main() {
    int temperature[7];
    for (int i = 0; i < 7; i++) {
        cin >> temperature[i];
    }
    showTemp(temperature);
    return 0;
}