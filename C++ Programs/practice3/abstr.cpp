// Create an abstract class Employee with pure virtual function calculatePay(). Derive HourlyEmployee and SalariedEmployee that implement the function differently.
#include<iostream>
using namespace std;
class Employee{
	public:
	virtual void calculatePay() = 0;
};
class HourlyEmployee:public Employee{
	int rate;
	int hrs;
	public:
	// default constr taking values
	HourlyEmployee(){
		rate = 100;
		hrs = 7;
	}
	// method defined for HourlyEmployee
	void calculatePay(){
		int sal_he = rate*hrs;
		cout<<"pay for hourly employee is "<<sal_he<<endl;
	}
};
class SalariedEmployee:public Employee{
	int sal_se;
	int tax;
	public:
	// default constr taking values
	SalariedEmployee(){
		sal_se = 120000;
		tax = 0.5;
	}
	// method defined for SalariedEmployee
	void calculatePay(){
		int cal_sal_se = sal_se-sal_se*tax;
		cout<<"salary for salaried employee is "<<cal_sal_se<<endl;
	}
};

int main(){
	Employee* e1 = new HourlyEmployee();
	Employee* e2 = new SalariedEmployee();

	e1->calculatePay();	// calling method for hourly employee
	e2->calculatePay();	// calling method for salaried employee
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice3> ./abstr.exe
pay for hourly employee is 700
salary for salaried employee is 120000*/