#include <iostream>
#include <string>
using namespace std;

class String1 {
    string buffer;   // using std::string instead of char*
public:
    String1() {
        buffer = "";
    }
    String1(const string &s) {
        buffer = s;
    }

    void display() const {
        cout << buffer;
    }
};

class Date {
    int dd, mm, yy;
public:
    Date(int d = 1, int m = 1, int y = 2000) {
        dd = d;
        mm = m;
        yy = y;
    }

    void display() const {
        cout << dd << "/" << mm << "/" << yy;
    }
};

class Employee { // container class
    int eid;
    String1 ename;  // contained objects
    Date bdate;     // contained objects
public:
    Employee(int i, const string &en, int d, int m, int y)
        : ename(en), bdate(d, m, y) {
        eid = i;
    }

    virtual float ComputeSalary() { return 0; }

    virtual void display() {
        cout << "Employee ID: " << eid << "\nName: ";
        ename.display();
        cout << "\nBirth Date: ";
        bdate.display();
        cout << "\n";
    }
};

class wageEmployee : public Employee {
    int hrs;
    int rate;
public:
    wageEmployee(int i, const string &en, int d, int m, int y, int h, int r)
        : Employee(i, en, d, m, y) {
        hrs = h;
        rate = r;
    }

    float ComputeSalary() override {
        return hrs * rate;
    }

    void display() override {
        Employee::display();
        cout << "Hours: " << hrs << ", Rate: " << rate
             << ", Salary: " << ComputeSalary() << "\n";
    }
};

class SalesPerson : public wageEmployee {
    float sales;
    float comm;
public:
    SalesPerson(int i, const string &en, int d, int m, int y, int h, int r, float s, float c)
        : wageEmployee(i, en, d, m, y, h, r) {
        sales = s;
        comm = c;
    }

    float ComputeSalary() override {
        return wageEmployee::ComputeSalary() + sales * comm;
    }

    void display() override {
        wageEmployee::display();
        cout << "Sales: " << sales << ", Commission: " << comm
             << ", Total Salary: " << ComputeSalary() << "\n";
    }
};

int main() {
    wageEmployee w1(101, "Oggy", 15, 9, 2002, 40, 200);
    SalesPerson s1(102, "Shinchan", 20, 5, 2000, 35, 150, 50000, 0.05);

    cout << "Wage Employee:\n";
    w1.display();

    cout << "Sales Person:\n";
    s1.display();

    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice> ./containment.exe
Wage Employee:
Employee ID: 101
Name: Oggy
Birth Date: 15/9/2002
Hours: 40, Rate: 200, Salary: 8000
Sales Person:
Employee ID: 102
Name: Shinchan
Birth Date: 20/5/2000
Hours: 35, Rate: 150, Salary: 7750
Sales: 50000, Commission: 0.05, Total Salary: 7750*/