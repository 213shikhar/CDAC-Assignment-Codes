// operator overloading for addition, subtraction, multiplication
#include <iostream>
using namespace std;
class complex1{
    
    int real;
    int imag;
    public:
        complex1(){ // default
            real=7;
            imag=4;
        }

        complex1(int r, int i){ // param
            real = r;
            imag = i;
        }

        void display()
        {
            cout<<real<<"+ i"<<imag<<endl;
        }
        
        // function for addition
        complex1 operator+(const complex1 &c)
        {
            complex1 t;
            t.real=real+c.real;
            t.imag=imag+c.imag;
            return t;
        }

        // function for subtraction
        complex1 operator-(const complex1 &c){
            complex1 t;
            t.real = real-c.real;
            t.imag = imag-c.imag;
            return t;
        }

        // function for multiplication
        complex1 operator*(const complex1 &c)
        {
            complex1 t;
            t.real=real*c.real;
            t.imag=imag*c.imag;
            return t;
        }
    
};

int main()
{
    complex1 c1, c2, c3, c4, c5, c6;  //calling default constructor
    c1.display();

    complex1 c5(3, 6); // assigning our values (paramC)
    
    c3=c1+c2;   // addition -> c1.operator(c2)
    c3.display();

    c4=c1*c3;   // multiplication -> c1.operator(c3)
    c4.display();

    c6 = c1-c5; // subtraction -> c6.operator(c5)
    c6.display();

    return 0;
}