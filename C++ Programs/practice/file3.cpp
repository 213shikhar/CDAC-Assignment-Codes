
#include<iostream>
using namespace std;

class Dog{
    const string name;
    public:
    // initializer sytax
    Dog(string n):name(n){}

    string setName() const{
        // name = "Tommy";
        return name;
    }
    void getName(){
        cout<<name;
    }
    void sitting() const{
        cout<<"Dog is sitting"<<endl;
    }
};


int main(){
    Dog o1("Tommy"); 
    
    // Dog o2;
    o1.getName();

    o1.sitting();
    // o2.sitting();
}