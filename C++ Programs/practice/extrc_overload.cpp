// extraction >> operator overloading

#include <iostream>
using namespace std;
class complex1
{
    int real;
    int imag;
    public:

    complex1()  //default constructor
    {
      real=20;
      imag=30;
    }
    complex1(int r,int i)  //parameterized constructor
    {
      real=r;
      imag=i;
    }
    void display()
    {
        cout<<real<<"+ i "<<imag<<endl;
    }
    
    friend istream& operator>>(istream&,complex1&);
};

istream& operator>>(istream &i,complex1 &c)
{
    cout << "Enter Real: ";
    i>>c.real;
    cout << "Enter Imagin: ";
    i>>c.imag;
    return i;
}
int main()
{
    complex1 c1;  //calling default constructor
    complex1 c2(1,2);

    // >> overloading
    complex1 k;
    cout<<"Enter complex no."<<endl;
    cin>>k;
    k.display();

    return 0;
}