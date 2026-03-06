// A sports academy wants to calculate the average score of three matches for a cricket player. Use arithmetic operators.
#include <iostream>
using namespace std;
int main() {
    int s1, s2, s3;
    cout<<"Enter the three score: ";
    cin>>s1>>s2>>s3;

    int avg_score = (s1+s2+s3)/3;
    cout<<"The average score is: "<<avg_score<<endl;

    return 0;
}