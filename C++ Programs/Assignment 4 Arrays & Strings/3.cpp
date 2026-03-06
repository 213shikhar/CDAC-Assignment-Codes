// Create a program to store the names of 5 cities in an array and display them in reverse order.
#include<iostream>
using namespace std;

int main() {
    string cities[5];
    cout<<"Enter Cities:";
    for(int i=0;i<5;i++) {
        cin>>cities[i];
    }

    for(int i=0;i<5;i++) {
        cout<<"[ "<<cities[i]<<" ]";
    }
    cout<<endl;
    cout<<endl;
    for(int i=4;i>=0;i--) {
        cout<<"[ "<<cities[i]<<" ]";
    }
    return 0;
}