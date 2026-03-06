// Practicing making different files for classes or creating header files

// QUESTION 1 Create a class BankAccount with data members: account number, name, and balance. Write member functions to deposit and withdraw money. Create objects for 3 customers and perform transactions.

#include <iostream>
#include "BankAccount.h"

int main(){
    // creating 3 objects
    BankAccount c1(101, "Alice", 500.00);
    BankAccount c2(102, "Shikhar", 1500.00);
    BankAccount c3(103, "Bob", 300.00);

    cout<<"Initial Display:"<<endl;
    c1.display();
    cout<<endl;
    c2.display();
    cout<<endl;
    c3.display();
    cout<<endl;
    c2.deposit(1500.00);
    c2.display();   
}