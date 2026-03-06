#include <iostream>
using namespace std;

int main() {
    int a=2;
    int b=3;
    int *p = &a;
    int *q = &b;
    int t = *p;
    *p = *q;
    *q = t;
    cout << a <<endl; cout<< b << endl;
}