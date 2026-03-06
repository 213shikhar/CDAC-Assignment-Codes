#include <iostream>
using namespace std;

int main() {
    int x, *y, z, *q;
    x=3; // value
    y=&x; // y mein address of x hai
    cout<<"x value: "<<x<<endl; // 3
    cout<<"adress of x: "<<y<<endl; // 4324124414
    cout<<"value at y: "<<*y<<endl; //3
    cout<<"value at y + 1: "<<*y+1<<endl; // 4
    cout<<"?: "<<*(y+1)<<endl; // ask
    z=*(&x);    // 3 ()
    cout<<"value at address x: "<<z<<endl;
    q = &*y;
    cout<<"?: "<<*q<<endl;
    cout<<"?: "<<q<<endl;


}