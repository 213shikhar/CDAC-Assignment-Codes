// Write a program to demonstrate the effect of pre-increment and post-increment operators in calculating a sequence of numbers.
#include <iostream>
using namespace std;

int main() {
    int x = 1;
    cout<<"Showing post-increment"<<endl;
    cout<<"Original value of x: "<< x <<endl;
    cout<<"After post-increment "<<x++;

    cout<<endl;
    cout<<endl;

    cout<<"Showing pre-increment"<<endl;
    cout<<"New value of x: "<< x <<endl;
    cout<<"After pre-increment "<<++x;

    return 0;
}