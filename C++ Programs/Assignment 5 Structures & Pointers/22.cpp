#include <iostream>
using namespace std;
int main() {
    int a, b;
    cin>>a>>b;
    int *p=&a, *q=&b;

    if (*p>*q) {
        cout<<"p points to larger value.";
    }
    else {
        cout<<"q points to larger value.";
    }

    return 0;
}