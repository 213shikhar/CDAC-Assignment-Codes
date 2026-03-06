// Create a class Complex to represent complex numbers. Overload the + operator to add two complex numbers.
#include<iostream>
using namespace std;
class Complex1{
    int real;
    int imag;
    public:
        // creating default constructor with default values
        Complex1(){
            real=5;
            imag=2;
        }
        // initializer syntax to take params for c2 obj
        Complex1(int r, int i):real(r), imag(i){}
        // '+' overloading function
        Complex1 operator +(const Complex1 &c){
            Complex1 t;
            t.real = real+c.real;
            t.imag = imag+c.imag;
            return t;
        }
        // to display
        void display(){
            cout<<real<<"+"<<imag<<"i"<<endl;
        }
};
int main(){
    Complex1 c1;
    Complex1 c2(3,8);
    Complex1 c3;
    c3 = c1+c2;
    c1.display();
    c2.display();
    cout<<endl;
    c3.display();
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./opr_ovl.exe 
5+2i
3+8i

8+10i*/