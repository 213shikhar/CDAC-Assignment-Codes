// Create a class Employee, derive Manager and Clerk, both having different allowances.
#include <iostream>
using namespace std;
// Base class
class Employee {
protected:
    string name;
    double basicSalary;
public:
    Employee(string n, double sal) {
        name = n;
        basicSalary = sal;
    }
    virtual void showDetails() {
        cout << "Name: " << name << endl;
        cout << "Basic Salary: " << basicSalary << endl;
    }
    virtual double calculateSalary() = 0; // pure virtual function
};
class Manager : public Employee {
private:
    double allowance;
public:
    Manager(string n, double sal) : Employee(n, sal) {
        allowance = 0.3 * sal;
    }
    double calculateSalary() override {
        return basicSalary + allowance;
    }
    void showDetails() override {
        cout << "Manager Details:" << endl;
        Employee::showDetails();
        cout << "Allowance: " << allowance << endl;
        cout << "Total Salary: " << calculateSalary() << endl;
    }
};
class Clerk : public Employee {
private:
    double allowance;
public:
    Clerk(string n, double sal) : Employee(n, sal) {
        allowance = 0.1 * sal;
    }
    double calculateSalary() override {
        return basicSalary + allowance;
    }
    void showDetails() override {
        cout << "Clerk Details: " << endl;
        Employee::showDetails();
        cout << "Allowance: " << allowance << endl;
        cout << "Total Salary: " << calculateSalary() << endl;
    }
};
int main() {
    Manager m1("Shikhar", 50000);
    Clerk c1("Amit", 25000);

    m1.showDetails();
    c1.showDetails();

    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh12.exe

Manager Details:
Name: Shikhar
Basic Salary: 50000
Allowance: 15000
Total Salary: 65000
Clerk Details:
Name: Amit
Basic Salary: 25000
Allowance: 2500
Total Salary: 27500*/