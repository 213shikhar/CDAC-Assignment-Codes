// Demonstrate dynamic_cast by creating a base class Animal and derived classes Dog and Cat. Use dynamic_cast to check if a base class pointer actually points to a Dog or Cat object.
#include<iostream>
using namespace std;
class Animal{
	public:
	virtual void desc(){
		cout<<"this is animal class"<<endl;
	}
};
class Dog:public Animal{
	public:
	void desc(){
		cout<<"this is dog class"<<endl;
	}
};
class Cat:public Animal{
	public:
	void desc(){
		cout<<"this is cat class"<<endl;
	}
};
int main(){
	Animal *a1 = new Dog();
	Animal *a2 = new Cat();
    cout<<"type of base class pointing objects!"<<endl;
	cout<<typeid(a1).name()<<endl;
	cout<<typeid(a2).name()<<endl;
    
    // converting Dog class using dynamic_cast
    Dog* d1 = dynamic_cast<Dog*>(a1);
	cout<<typeid(d1).name()<<endl;
    if (d1){
        cout << "Cast successful!\n";
        d1->desc(); // derived obj is calling derived(its own desc())
    	}
	else{
        cout << "Cast failed!\n";
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice3> ./dcast.exe
P6Animal
P6Animal
P3Dog
Cast successful!
this is dog class*/