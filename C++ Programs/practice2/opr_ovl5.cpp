// A class Fraction has numerator and denominator. Overload the / operator to divide two fractions.
#include<iostream>
using namespace std;
class Fraction{
    float num;
    float den;
    public:
    // default constr
    Fraction(){
        num=9;
        den=10;
    }
    // initializer syntax for param contr
    Fraction(int n, int d):num(n), den(d){}
    // / overloading
    Fraction operator /(const Fraction &f){
        Fraction t;
        t.num = num * f.den;
        t.den = den * f.num;
        return t;
    }
    void display(){
        cout<<num<<"/"<<den<<endl;
    }
};
int main(){
    Fraction f1;
    Fraction f2(2,8);
    f1.display();
    f2.display();
    cout<<endl;
    Fraction f3;
    f3 = f1/f2;
    f3.display();
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./opr_ovl5.exe
9/10
2/8

72/20*/