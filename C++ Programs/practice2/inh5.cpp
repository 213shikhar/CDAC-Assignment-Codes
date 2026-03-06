// Define a class Animal, derive Mammal from it, and then derive Dog from Mammal. Demonstrate constructor calling order.
#include<iostream>
using namespace std;
class Animal{
    public:
    Animal(){
        cout<<"Constructor of class Animal"<<endl;
    }
};
class Mamal:public Animal{
    public:
	    int legs;
	Mamal(){
        cout<<"Constructor of class Mamals"<<endl;
    }
};
class Dog:public Mamal{
	public:
	Dog(){
        cout<<"Constructor of class Dog"<<endl;
    }
};
int main(){
	Dog d1;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh5.exe
Constructor of class Animal
Constructor of class Mamals
Constructor of class Dog*/