// Create a program to input age. Throw an exception if the age is less than 18 and display “Not Eligible to Vote.”
#include<iostream>
using namespace std;
int main(){
    int age;
    cin>>age;
    try{
        if(age<18){
            throw runtime_error("Not elogible to vate");
        }
        cout<<"you are eligible to vote!"<<endl;
    }
    catch(runtime_error &e){
        cout<<"exception caught: "<<e.what()<<endl;
    }
    cout<<"program finished"<<endl;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice4> ./excp2.exe
15
exception caught: Not elogible to vate
program finished*/