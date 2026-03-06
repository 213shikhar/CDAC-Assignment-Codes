// A class Employee contains id and salary. Show how a const object restricts access only to const functions.
#include<iostream>
using namespace std;
class Employee{
    int id;
    mutable int salary;     //made mutable, change later
    public:
        //initializer syntax
        Employee(int i, int s):id(i), salary(s){}

        // const-method
        void showSalary() const{
            cout<<salary<<endl;
            salary=20001;   // since made mutable otherwise unmodifiable
            cout<<salary<<endl;   
        }

        // non-const method
        void showId(){
            cout<<id<<endl;
        }
};

int main(){
    Employee e(210, 21000);
    cout<<"Info for e";
    e.showId();
    e.showSalary();
    cout<<endl;

    const Employee e2(213, 800999);
    cout<<"Info for e2:"<<endl;
    e2.showSalary();
    // e2.showId();     // won't run since showId is a non-const method
}