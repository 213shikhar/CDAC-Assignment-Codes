#include<iostream>
using namespace std;
class Employee{
    public:
        int empId;
        int salary;
        Employee(int eid, int sal):empId(eid), salary(sal){}
};
class Manager:public Employee{
    public:
        string department;
        Manager(int eid, int sal, string dept) : Employee(eid, sal), department(dept) {}
        
        void display(){
            cout << "EmpID: " << empId 
                 << ", Department: " << department 
                 << ", Salary: " << salary << endl;
        }
};
int main(){
    Manager m1(2, 1200000, "SWE");
    m1.display();
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh3.exe
EmpID: 2, Department: SWE, Salary: 1200000*/