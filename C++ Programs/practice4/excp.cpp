// Write a program to divide two numbers. Throw an exception if the denominator is zero and handle it using try-catch.
#include<iostream>
using namespace std;
int main(){
    int num;
    cin>>num;
    int den;
    cin>>den;
    try{
        if(den==0){
            throw runtime_error("Division by 0 not allowed");
        }
        double res = num/den;
        cout<<res<<endl;
    }
    catch(runtime_error &e){
        cout<<"exception caught: "<<e.what()<<endl;
    }
    cout<<"Program finished"<<endl;
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice4> ./exception1.exe
6
0
exception caught: Division by 0 not allowed
Program finished*/