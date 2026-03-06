// Demonstrate static_cast by converting a double to int, and also by safely casting between base and derived class pointers.
#include<iostream>
using namespace std;

int main(){
	// static_cast
	int x = 10;
	double y = 5.4;
	// x+=y;	// 4 operations
    // converting double y to int y
	x+=static_cast<int>(y);	// 3 operations
    cout<<"value of x: "<<x<<endl;
    cout<<typeid(y).name()<<endl;   // d -> double
    cout<<typeid(x).name()<<endl;   // i -> int
    return 0;
}
/*value of x: 15
d
i*/