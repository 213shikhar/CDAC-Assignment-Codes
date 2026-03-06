// Define a base class Employee with virtual function calculateSalary(). Derive classes Manager and Developer, each calculating salary differently. Use a base class pointer to call correct functions.
#include<iostream>
using namespace std;
class Employee{
	public:
	virtual void calculateSalary(){
		cout<<"salary() of base class"<<endl;
	}
};
class Manager:public Employee{
	string mname;
	int mid;
	public:
	int gross_sal;
	double tax;
	// initializer syntax
	Manager(){
		mname = "Shikhar";
		mid = 213;
		gross_sal=2100000;
		tax=0.45;
	}	
	void calculateSalary(){
		int sal = gross_sal-(gross_sal*tax);
		cout<<"Salary for Manager: "<<mid<<" "<<mname<<" is "<<sal<<endl;
	}
};
class Developer:public Manager{
	string dname;
	int did;
	public:
	// initializer syntax
	Developer(){
		dname="Nobita";
		did=221;
		gross_sal=1900000;
		tax=0.35;
	}
	void calculateSalary(){
		int sal = gross_sal-(gross_sal*tax);
		cout<<"Salary for Developer: "<<did<<" "<<dname<<" is "<<sal<<endl;
	}
};
int main(){
	Employee *e1 = new Manager(); // created a base class pointer that points to obj of Manager class
	Employee *e2 = new Developer(); // created a base class pointer that points to obj of Developer class
	e1->calculateSalary();
	e2->calculateSalary();
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice3> ./runPoly2.exe
Salary for Manager: 213 Shikhar is 1155000
Salary for Developer: 221 Nobita is 1235000*/