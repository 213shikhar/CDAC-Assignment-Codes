#include <iostream>
using namespace std;

int main() {
    int n;
    cin >> n;
    int *p = new int[n];
    for (int i = 0; i < n; i++) cin >> p[i];

    int *q = p;
    int *r = p+n-1;

    while (q < r) {
        int t=*q;
        *q=*r;
        *r=t;
        q++;
        r--;
    }
    for (int i = 0; i < n; i++) cout << p[i] << " ";
    delete[] p;
}