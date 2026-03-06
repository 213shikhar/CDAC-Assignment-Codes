#include <iostream>
using namespace std;
int main() {
    int n;
    cout << "Enter n: "; cin >> n;
    int a[n];
    for(int i=0;i<n;i++)
        cin >> a[i];
    int *p=a;
    for(int i=0;i<n;i++)
        cout << "Address: " << (p+i) << " Value: " << *(p+i) << endl;
    return 0;
}