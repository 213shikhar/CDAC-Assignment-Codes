// Create a class Bank with a static data member interestRate. Write functions to set and display interest rate. Show that it is shared among all objects.
#include<iostream>
using namespace std;
class Bank{
	static float interestRate;  //declared static data member
	public:
		static void setRate(float rate){
			interestRate = rate;	
		}

		void display(){
			cout<<interestRate<<"%"<<endl;
		}
};
float Bank::interestRate=0.0;
int main(){
	Bank b1, b2, b3;
    // initial rate: 0%
	b1.display();
	b2.display();
	b3.display();
	
	b1.setRate(5);  // setting rate using object
	
	b1.display();
	b2.display();
	b3.display();

    Bank::setRate(5.5);     // setting rate using class name

    b1.display();
	b2.display();
	b3.display();
}