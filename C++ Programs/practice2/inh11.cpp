// Define a class Shape, derive Circle and Rectangle from it, and calculate area in each derived class.
#include <iostream>
#include <cmath>
using namespace std;
class Shape {
public:
    virtual void area() = 0; // Pure virtual function
};
class Circle : public Shape {
private:
    double radius;
public:
    Circle(double r) {
        radius = r;
    }
    void area() override {
        double a = M_PI * radius * radius;
        cout << "Area of Circle = " << a << endl;
    }
};
class Rectangle : public Shape {
private:
    double length, breadth;
public:
    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }

    void area() override {
        double a = length * breadth;
        cout << "Area of Rectangle = " << a << endl;
    }
};
int main() {
    Shape* s;
    Circle c1(5);
    Rectangle r1(4, 6);
    s = &c1;
    s->area();
    s = &r1;
    s->area();
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh11.exe
Area of Circle = 78.5398
Area of Rectangle = 24*/