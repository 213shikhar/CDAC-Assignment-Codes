// Create a class Shape, derive Polygon, and further derive Triangle. Each class should have methods that get extended in derived classes.
#include <iostream>
using namespace std;
class Shape {
public:
    virtual void display() {
        cout << "This is a shape" << endl;
    }
};
class Polygon : public Shape {
public:
    void display() override {
        Shape::display();  // extend base class method
        cout << "This is a polygon" << endl;
    }
};
class Triangle : public Polygon {
public:
    void display() override {
        Polygon::display();  // extend polygon behavior
        cout << "This is a triangle" << endl;
    }
};
int main() {
    Triangle t1;
    t1.display();
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh6.exe
This is a shape
This is a polygon
This is a triangle*/