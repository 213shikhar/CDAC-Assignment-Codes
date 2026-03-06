// Create an abstract class Vehicle with pure virtual function drive(). Derive classes Car and Bike that implement drive(). Demonstrate polymorphism by calling drive() on different vehicles.
#include<iostream>
using namespace std;
class Vehicle{
	public:
	virtual void drive()=0; // this funt. declaration (posible with =0)
};
class Car:public Vehicle{
	public:
	Car(){}
	void drive(){   // this is funct. definition
		cout<<"Car is being driven"<<endl;
	}
};
class Bike:public Vehicle{
	public:
	Bike(){}
	void drive(){   // this funct. definition
		cout<<"Bike is being driven"<<endl;
	}
};
int main(){
	Car c;
	c.drive();  // method of Car
	Bike b;
	b.drive();  // method of Bike
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice3> ./runPoly4.exe
Car is being driven
Bike is being driven*/