// A simple calculator program using switch: user enters two numbers and chooses operation (+, -, *, /).
#include<iostream>
using namespace std;
int main(){
    while(true){
        double a, b;
        char op;
        cout << "Enter two numbers: ";
        cin >> a >> b;
        cout << "Enter operation (+, -, *, /, q to quit): ";
        cin >> op;
        if(op=='q') break;
        switch(op){
            case '+': cout << "Result = " << a+b << "\n"; break;
            case '-': cout << "Result = " << a-b << "\n"; break;
            case '*': cout << "Result = " << a*b << "\n"; break;
            case '/': if(b!=0) cout << "Result = " << a/b << "\n"; else cout << "Division by zero error!\n"; break;
            default: cout << "Invalid operator\n";
        }
    }
    return 0;
}