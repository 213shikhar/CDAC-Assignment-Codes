// Two friends want to compare their exam scores. Write a program using logical operators to decide who scored higher and whether both have passed (marks ≥ 40).
#include<iostream>
using namespace std;
int main() {
    int s1;
    int s2;
    while(1) {
        cout<<"\nEnter S1: ";
        cin>>s1;
        cout<<"Enter S2: ";
        cin>>s2;
        if (s1>=40 && s2>=40) {
            cout<<"Both have passed.\n";
            if (s1>s2) {
                cout<<"S1 has more score than S2.";
            }
            else if (s2>s1) {
                cout<<"S2 has more score than S1.";
            }
            else {
                cout<<"Both score same.";
            }
        }
        else if (s1>=40 || s2>=40) {
            cout<<"Only one is passed.\n";
            if (s1>s2) {
                cout<<"S1 has more score than S2.";
            }
            else if (s2>s1) {
                cout<<"S2 has more score than S1.";
            }
            else {
                cout<<"Both score same.";
            }
        }
        else {
            cout<<"Both failed.\n";

            if (s1>s2) {
                cout<<"S1 has more score than S2.";
            }
            else if (s2>s1) {
                cout<<"S2 has more score than S1.";
            }
            else {
                cout<<"Both score same.";
            }
        }
    }
    return 0;
}