#include <iostream>
using namespace std;
int main() {
    int n;
    cout << "Enter n: ";
    cin >> n;
    int a[n], b[n];
    for(int i=0;i<n;i++)
        cin >> a[i];
    for(int i=0;i<n;i++)
        cin >> b[i];
    int *p=a, *q=b;
    for(int i=0;i<n;i++) {
        int t=*(p+i);
        *(p+i)=*(q+i);
        *(q+i)=t;
    }
    cout << "After swap arrays:\n";
    for(int i=0;i<n;i++)
        cout << a[i] << " "; cout << endl;
    for(int i=0;i<n;i++)
        cout << b[i] << " ";
    return 0;
}