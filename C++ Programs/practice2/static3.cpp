// A class Company has employee name and salary, but a static member companyName. Show that all employees share the same company name.
#include<iostream>
using namespace std;
class Company{
	string e_name;
	int salary;
	static string c_name;
	public:
		Company(string n, int s):e_name(n), salary(s){}
		
		void display(){
			cout<<e_name<<" placed at "<<c_name<<" with a package of "<<salary<<endl;
		}
		
};
string Company::c_name="Google";
int main(){
	Company o1("Shikhar", 3500000);
	Company o2("Adam", 1900000);
	Company o3("Jace", 2400000);

	o1.display();
	o2.display();
	o3.display();
}