// operator overloading for pre and post decrement
#include<iostream>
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

        // pre-decrement
        complex1 operator --(){
            --real;
            --imag;
            return *this;
        }

        // post-decrement
        complex1 operator --(int){
            real--;
            imag--;
            return *this;
        }
};

int main(){
    complex1 c1;
    complex1 c2(2, 7);
    
    cout<<"pre-decrement"<<endl;
    --c1;
    c1.display();
    
    cout<<"post-decrement"<<endl;
    c2--;
    c2.display();
}