// A company gives a bonus of 10% of salary if the employee has completed more than 5 years in the company. Write a program that uses arithmetic and relational operators to calculate the bonus.
#include <iostream>
using namespace std;
int main() {
    int emp_work;
    int sal;
    while (true) {
        cout << "Years worked: ";
        cin >> emp_work;
        cout << "Enter Salary: ";
        cin >> sal;
        if (emp_work > 5) {
            int b = sal*0.10;
            sal += b;
            cout << "Your bonus is: "<< b << "\nEmployee salary: " << sal;
        }
        else {
            cout << "No Bonus. Your Salary is: " << sal;
        }
        cout << endl;
        cout << endl;
    }
    return 0;
}