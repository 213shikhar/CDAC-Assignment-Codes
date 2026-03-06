// simple example of inheritance
#include<iostream>
using namespace std;
class Animal{
    public:
        string species;
        void eat(){
            cout<<" is eating!"<<endl;
        }
};

class Dog : public Animal{
    public:
        string name;
        void bark(){
            cout<<"dog is barking!"<<endl;
        }
};

int main(){
    Dog d1, d2, d3;
    d1.species = "bulldog"; // access to parent(base) member var
    d2.eat();
    cout<<endl;   // access to parent(base) method
    d3.name = "Muko";
    // summary
    cout << "My dog " << d3.name << " is a " << d1.species << " and right now";
    d2.eat();
}