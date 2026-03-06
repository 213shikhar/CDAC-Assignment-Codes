// Create a system where Employee is a base class, derived classes are FullTimeEmployee and PartTimeEmployee. Another class Project inherits from both employees to show hybrid inheritance.
#include <iostream>
using namespace std;
class Employee {
protected:
    string name;
    int empID;
public:
    Employee(string n = "Unknown", int id = 0) {
        name = n;
        empID = id;
    }
    void showEmployee() {
        cout << "Employee Name: " << name << ", ID: " << empID << endl;
    }
};
// Derived fte
class FullTimeEmployee : virtual public Employee {
protected:
    double monthlySalary;
public:
    FullTimeEmployee(string n = "Unknown", int id = 0, double sal = 0.0)
        : Employee(n, id) {
        monthlySalary = sal;
    }
    void showFullTime() {
        cout << "Full-Time Monthly Salary: " << monthlySalary << endl;
    }
};
// Derived
class PartTimeEmployee : virtual public Employee {
protected:
    double hourlyWage;
    int hoursWorked;
public:
    PartTimeEmployee(string n = "Unknown", int id = 0, double wage = 0.0, int hrs = 0)
        : Employee(n, id) {
        hourlyWage = wage;
        hoursWorked = hrs;
    }
    void showPartTime() {
        cout << "Part-Time Hourly Wage: " << hourlyWage
             << ", Hours Worked: " << hoursWorked << endl;
    }
};
// Hybrid Derived Class
class Project : public FullTimeEmployee, public PartTimeEmployee {
private:
    string projectName;
public:
    Project(string n, int id, double sal, double wage, int hrs, string pName)
        : Employee(n, id), FullTimeEmployee(n, id, sal), PartTimeEmployee(n, id, wage, hrs) {
        projectName = pName;
    }

    void showProject() {
        cout << "Project Information: " << endl;
        showEmployee();
        showFullTime();
        showPartTime();
        cout << "Assigned Project: " << projectName << endl;
        cout << "Total Cost to Company (CTC): "
             << (monthlySalary + (hourlyWage * hoursWorked)) << endl;
    }
};
int main() {
    Project p1("Shikhar", 101, 50000, 200, 10, "AI Research");
    p1.showProject();
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh15.exe
Project Information: 
Employee Name: Shikhar, ID: 101
Full-Time Monthly Salary: 50000
Part-Time Hourly Wage: 200, Hours Worked: 10
Assigned Project: AI Research
Total Cost to Company (CTC): 52000*/