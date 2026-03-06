#include <iostream>
using namespace std;
int main() {
    int n; cout << "Enter n: "; cin >> n;
    int *a=new int[n]; int sum=0;
    for(int i=0;i<n;i++){ cin >> a[i]; sum+=a[i]; }
    cout << "Average: " << (float)sum/n;
    delete[] a; return 0;
}