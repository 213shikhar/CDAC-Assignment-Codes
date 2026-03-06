// Create an abstract class Shape with a pure virtual function draw(). Derive Circle, Rectangle, and Triangle that implement draw().
#include<iostream>
using namespace std;
class Shape{
	public:
	virtual void draw()=0;	// a pvf
};
class Circle:public Shape{
	public:
	void draw(){
		cout<<"circle is being drawn"<<endl;
	}
};
class Rectangle:public Shape{
	public:
	void draw(){
		cout<<"a rectangle is being drawn"<<endl;
	}
};
class Triangle:public Shape{
	public:
	void draw(){
		cout<<"a triangle is being drawn"<<endl;
	}
};
int main(){
	Circle c;
	Rectangle r;
	Triangle t;

	c.draw();
	r.draw();
	t.draw();	
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice3> ./runPoly6.exe
circle is being drawn
a rectangle is being drawn
a triangle is being drawn*/