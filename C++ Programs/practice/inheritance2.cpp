// polymorphism in inheritance
// simple example of inheritance
#include<iostream>
using namespace std;
class Animal{
    public:
        virtual void sound(){
            cout<<"Animal makes a sound!"<<endl;
        }
};

class Dog : public Animal{
    public:
        void sound() override {
            cout<<"dog barks"<<endl;
        }
};

class Cat : public Animal{
    public:
        void sound() override {
            cout<<"cat meows"<<endl;
        }
};

int main(){
    Dog d1;

    // No Polymorphism
    d1.sound(); // calls to dog's sound()
    d1.Animal::sound(); // calls to dog's sound()

    // // remove virtual and override
    // Animal* a1;
    // Animal* a2;
    
    // a1 = &d1;
    // a1 -> sound(); // a1 points to dog but calling animal's sound() method
    // // not a polymorphism

    // Polymorphism in inheritance with virtual and override
    Animal* a3 = new Dog(); // a3 pointing to Dog's object allocated dynamically in heap
    Animal* a4 = new Cat();
    
    a3->sound(); // a3 will point dog's obj
    a4->sound();    // a4 will point cat's obj
}