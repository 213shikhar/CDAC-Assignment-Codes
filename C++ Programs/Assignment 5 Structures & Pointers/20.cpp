#include <iostream>
using namespace std;
int main() {
    int n;
    cin >> n;
    int a[n];
    for (int i = 0; i < n; i++)
        cin >> a[i];

    int pos = 0, neg = 0;
    int *p = a;
    for (int i = 0; i < n; i++) {
        if (*(p+i)>0)
            pos++;
        else if (*(p+i)<0)
            neg++;
    }
    cout << pos << endl;
    cout << neg << endl;
}