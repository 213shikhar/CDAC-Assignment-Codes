// Write a class Complex1 and use a friend function to add two complex numbers.
#include <iostream>
using namespace std;
class Complex1 {
    float real;
    float imag;
public:
    // Constructor
    Complex1(float r=0, float i=0) {
        real = r;
        imag = i;
    }
    // Friend function declaration
    friend Complex1 addComplex(Complex1 c1, Complex1 c2);

    // Function to display complex number
    void display() {
        cout << real << " + " << imag << "i" << endl;
    }
};
// Friend function definition
Complex1 addComplex(Complex1 c1, Complex1 c2) {
    Complex1 temp;
    temp.real = c1.real + c2.real;
    temp.imag = c1.imag + c2.imag;
    return temp;
}

int main() {
    Complex1 c1(3, 2);
    Complex1 c2(1, 4);

    cout << "First Complex No: ";
    c1.display();

    cout << "Second Complex No: ";
    c2.display();

    Complex1 sum = addComplex(c1, c2);
    cout << "Sum of Complex No.: ";
    sum.display();
    
    return 0;
}