// Create a base class Shape with a virtual function area(). Derive classes Circle and Rectangle that override area(). Demonstrate run-time polymorphism by storing different shapes in a base class pointer.
#include<iostream>
using namespace std;
class Shape{
    public:
    virtual void area(){
        cout<<"area() of base class -> Shape"<<endl;
    }
};
class Rectangle:public Shape{
    int length, breadth;
    public:
    Rectangle(){
        length = 3;
        breadth = 4;
    }
    void area(){
        cout<<"Area of rectangle: "<<length*breadth<<endl;
    }
};
class Circle:public Shape{
    int radius;
    public:
    Circle(){
        radius = 3;
    }
    void area(){
        cout<<"Area of circle: " <<3.14*radius*radius<<endl;
    }
};
int main(){
    Shape *s = new Shape();
    Shape *s1 = new Rectangle();
    Shape *s2 = new Circle();

    s->area(); // calling area() for Shape Class (Base class) 
    s1->area(); // calling area() for Rectangle class
    s2->area(); // calling area() for Circlec class
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice3> ./runPoly.exe
area() of base class -> Shape
Area of rectangle: 12
Area of circle: 28.26*/