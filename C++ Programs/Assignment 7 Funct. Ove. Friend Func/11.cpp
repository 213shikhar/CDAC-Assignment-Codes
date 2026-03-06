#include <iostream>
using namespace std;
class Employee {
private:
    int id;
    double salary;
public:
    // Constructor
    Employee(int empId, double empSalary) : id(empId), salary(empSalary) {}

    // A const member function
    void displayDetails() const {
        cout << "Employee ID: " << this->id << endl;
        cout << "Salary: " << this->salary << endl;
    }
    // A non-const member function
    void giveRaise(double amount) {
        this->salary += amount;
        cout << "Salary has been increased." << endl;
    }
};
int main() {
    const Employee const_emp(101, 75000.0);
    cout << "Displaying details for const_emp:" << endl;
    const_emp.displayDetails();
    Employee regular_emp(102, 80000.0);
    cout << "Initial details for regular_emp:" << endl;
    // Non-const objects can call const functions.
    regular_emp.displayDetails(); 
    cout << "\nGiving a raise to regular_emp..." << endl;
    // Non-const objects can call non-const functions.
    regular_emp.giveRaise(5000.0);
    cout << "\nUpdated details for regular_emp:" << endl;
    regular_emp.displayDetails();
    return 0;
}