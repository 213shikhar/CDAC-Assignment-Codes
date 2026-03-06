// Write a program to input marks of 5 subjects for a student and calculate total, average, and percentage.
#include<iostream>
using namespace std;

int main() {
    int marks[5];
    double avg, perc;
    cout<<"Enter Marks:";
    for(int i=0;i<5;i++) {
        cin>>marks[i];
    }
    int sum = 0;
    for(int i=0;i<5;i++) {
        sum+=marks[i];
    }
    cout<<"Total Marks:"<<sum<<endl;

    avg = sum/5;
    cout<<"Average:"<<avg<<endl;

    perc = (sum / 250.0) * 100.0;
    cout<<"Percentage:"<<perc<<endl;

    return 0;
}