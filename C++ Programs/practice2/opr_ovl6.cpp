// Define a class BankAccount with balance. Overload the > operator to compare two accounts by balance.
#include<iostream>
using namespace std;
class Bank{
    int balance;
        public:
            Bank(){
                balance=9000;
            }
            Bank(int b):balance(b){}
            // > overloading
            bool operator >(const Bank &bo){
                return balance<bo.balance;
            }
};
int main(){
    Bank a1;
    Bank a2(18900);
    if(a1>a2){
        cout<<"account 1 have more balance than account 2"<<endl;
    }
    else{
        cout<<"account 1 does not have more balance than account 2"<<endl;
    }
    return 0;
}

/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./opr_ovl10.exe
b1 is not cheaper than b2*/