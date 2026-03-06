// Define an abstract class Shape with pure virtual function perimeter(). Derive Square and Circle that implement it.
#include<iostream>
using namespace std;
class Shape{
	public:
	virtual void perimeter()=0;
};
class Square:public Shape{
	int side;
	public:
	Square(int a):side(a){}
	void perimeter(){
		cout<<"perimeter of square is: "<<4*side<<endl;
	}
};
class Circle:public Shape{
	int radius;
	public:
	Circle(int r):radius(r){}
	void perimeter(){
		cout<<"perimeter of circle: "<<2*3.14*radius<<endl;
	}
};
int main(){
	Shape* sh1 = new Square(3);
	Shape* sh2 = new Circle(5);

	sh1->perimeter();
	sh2->perimeter();
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice3> ./abstr2.exe
perimeter of square is: 12
perimeter of circle: 31.4*/