// STATIC MEMBER VARIABLE EXAMPLE
#include<iostream>
using namespace std;

class complex1{
    int real;
    int imag;
    static int count; // declared static
    public:
        complex1(){ // default
            real=10;
            imag=3;
            count++;
        }
        complex1(int r, int i){ // para const
            real = r;
            imag = i;
            count++;
        }
        complex1(const complex1(&c)){   // copy constr
            cout<<"This is the copy constructor"<<endl;
            real = c.real;
            imag = c.imag;
            count++;
        }
        void display(){
            cout<<real<<"+ i"<<imag<<endl;
        }
        static void ObjNum(){
            cout<<"Number of Objects Created: "<<count<<endl;
        }
};

int complex1::count=0; // initialize the static member VARIABLE

int main(){
    cout<<"STATIC MEMBER VARIABLE EXAMPLE"<<endl;

    complex1 o1;
    o1.display();   // calling default constr

    complex1 o2(12, 4); // calling para constr
    o2.display();

    complex1 o3(o2);    // calling copy constr
    o3.display();

    complex1 o4;    // counting number of object
    o4.ObjNum();

    return 0;
}