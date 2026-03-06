#include <iostream>
#include <string>
using namespace std;

class Employee {
protected:
    int empId;
    string name;
    double basicSalary;

public:
    Employee(int id, string n, double basic) {
        empId = id;
        name = n;
        basicSalary = basic;
    }

    virtual void calculateSalary() = 0;

    virtual ~Employee() {}
};


class PermanentEmployee : public Employee {
public:
    PermanentEmployee(int id, string n, double basic) : Employee(id, n, basic) {}

    void calculateSalary() override {
        double hra = 0.20 * basicSalary;
        double da  = 0.10 * basicSalary;
        double netSalary = basicSalary + hra + da;

        cout << "Employee ID: " << empId << endl;
        cout << "Name: " << name << endl;
        cout << "Basic Salary: " << basicSalary << endl;
        cout << "HRA: " << hra << endl;
        cout << "DA: " << da << endl;
        cout << "CTC: " << netSalary << endl;
    }
};

int main(){
    int id;
    string ename;
    double sal;
    cout << "employee id: "<< endl;
    cin >> id;
    
    cout << "employee name: "<< endl;
    cin >> ename;
    
    cout << "employee base salary: "<< endl;
    cin >> sal;
    Employee *emp = new PermanentEmployee(id, ename, sal);
    emp->calculateSalary();
}
/*PS C:\Users\shikh\Desktop\CDAC\C++\C++ Programs> ./a.exe
employee id: 
213
employee name: 
shikhar
employee base salary: 
130500
Employee ID: 213
Name: shikhar
Basic Salary: 130500
HRA: 26100
DA: 13050
CTC: 169650*/