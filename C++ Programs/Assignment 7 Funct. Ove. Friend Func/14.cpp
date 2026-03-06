#include <iostream>
using namespace std;

class Company {
    string employeeName;
    float salary;

    // Static member shared by all employees
    static string companyName;

public:
    // Constructor
    Company(string name, float sal) {
        employeeName = name;
        salary = sal;
    }

    // Static function to set company name
    static void setCompanyName(string cName) {
        companyName = cName;
    }

    // Function to display employee details
    void displayEmployee() {
        cout << "Employee: " << employeeName
             << ", Salary: " << salary
             << ", Company: " << companyName << endl;
    }
};

// Initialize static member
string Company::companyName = "Unknown";

int main() {
    // Set company name (shared by all employees)
    Company::setCompanyName("Tech Solutions Pvt. Ltd.");

    Company e1("Alice", 50000);
    Company e2("Bob", 60000);
    Company e3("Charlie", 55000);

    cout << "Employees working in the company:" << endl;
    e1.displayEmployee();
    e2.displayEmployee();
    e3.displayEmployee();

    // Change company name once
    cout << "\nCompany name changed...\n" << endl;
    Company::setCompanyName("Global Innovations Ltd.");

    e1.displayEmployee();
    e2.displayEmployee();
    e3.displayEmployee();

    return 0;
}