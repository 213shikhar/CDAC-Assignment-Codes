#include <iostream>
using namespace std;

int main() {
    int n = 10;
    int *p = &n;
    int **q = &p;

    cout<<"Value of n = "<<**q<<endl;
}