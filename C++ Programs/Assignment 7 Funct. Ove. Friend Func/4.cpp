#include<iostream>
using namespace std;
class Employee{
    // member variables
    int empId;
    string name;
    int salary;
    // methods
    public:
        void setData(string name, int empId){   // method 1 with 2 param
            cout<<name<<" "<<empId<<endl;
        }
        void setData(string name, int empId, int salary){ // method 2 with 3 param
            cout<<name<<" "<<empId<<" "<<salary<<endl;
        }
};
int main(){
    Employee o1;
    o1.setData("Shikhar", 001);

    Employee o2;
    o2.setData("Alice", 002, 1200000);
}