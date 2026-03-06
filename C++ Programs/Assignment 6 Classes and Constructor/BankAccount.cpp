// THIS IS THE CLASS DEFINITION: BANK ACCOUNT
#include "BankAccount.h"
#include <iostream>

BankAccount::BankAccount(int accNum, string customerName, double initialBalance) {
    accountNumber = accNum;
    name = customerName;
    balance = initialBalance;
}

void BankAccount::deposit(double amount){
    if(amount > 0){
        balance += amount;
        cout << "Amount Deposited!";
    }
    else{
        cout << "Invalid amount";
    }
}

void BankAccount::withdraw(double amount){
    if(amount > 0 && amount <= balance){
        balance -= amount;
        cout << "Amount Withdrawn!";
    }
    else if(balance<amount){
        cout << "Insufficient balance!";
    }
    else{
        cout << "Invalid amount!";
    }
}

void BankAccount::display(){
    cout<<"Name: "<<name<<endl;
    cout<<"Account Number: "<<accountNumber<<endl;
    cout<<"Balance: "<<balance<<endl;
}