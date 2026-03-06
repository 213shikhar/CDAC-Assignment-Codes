// Define an abstract class Appliance with pure virtual function turnOn(). Derive classes Fan and Light and implement the function.
#include<iostream>
using namespace std;
class Appliance{
	public:
	virtual void turnOn()=0;
};
class Fan:public Appliance{
	public:
	void turnOn(){
		cout<<"Fan is turned on"<<endl;
	}
};
class Light:public Appliance{
	public:
	void turnOn(){
		cout<<"Light is turned on"<<endl;
	}
};
int main(){
	Fan f;
	f.turnOn();
	
	Light l;
	l.turnOn();
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice3> ./runPoly5.exe
Fan is turned on
Light is turned on*/