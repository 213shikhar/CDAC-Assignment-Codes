// Create a class Student with name and roll number. Create a const object and ensure that only constant member functions can be accessed.
#include<iostream>
using namespace std;
class Student{
    int roll_no;
    string name;
    public:
    // constructor
    Student(int r, string n):roll_no(r), name(n){}
    // const method
    void showDetails() const{
        cout<<name<<" "<<roll_no<<endl;
    }
    void getName() const{
        cout<<name<<endl;
    }
    // non-const method
    void getDetails(){
        cout<<name<<" "<<roll_no<<endl;
    }
};

int main(){
    const Student s1(213, "shikhar");
    s1.getName();
    s1.showDetails();
    // s1.getDetails(); // will not run

    return 0;
}

// #include <iostream>
// #include <string>
// using namespace std;

// // Base class
// class Employee {
// protected:
//     int empId;
//     string name;
//     double basicSalary;

// public:
//     Employee(int id, string n, double basic) {
//         empId = id;
//         name = n;
//         basicSalary = basic;
//     }

//     // Virtual function
//     virtual void calculateSalary() = 0;

//     // Virtual destructor
//     virtual ~Employee() {}
// };

// // Derived class
// class PermanentEmployee : public Employee {
// public:
//     PermanentEmployee(int id, string n, double basic)
//         : Employee(id, n, basic) {}

//     void calculateSalary() override {
//         double hra = 0.20 * basicSalary;
//         double da  = 0.10 * basicSalary;
//         double netSalary = basicSalary + hra + da;

//         cout << "Employee ID: " << empId << endl;
//         cout << "Name: " << name << endl;
//         cout << "Basic Salary: " << basicSalary << endl;
//         cout << "HRA (House Rent Allowance) (20%): " << hra << endl;
//         cout << "DA (Dearness Allowance) (10%): " << da << endl;
//         cout << "Net Salary    : " << netSalary << endl;
//     }
// };

// int main() {
//     Employee* emp = new PermanentEmployee(101, "Shikhar", 30000);
//     emp->calculateSalary();
//     delete emp;
//     return 0;
// }
