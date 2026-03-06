#include<iostream>
using namespace std;
int main() {
    int a = 0, b = 1, next;
    cout << "First 10 Fibonacci numbers: ";
    for(int i=1; i<=10; i++) {
        cout << a << " ";
        next = a + b;
        a = b;
        b = next;
    }
    cout << endl;
    return 0;
}