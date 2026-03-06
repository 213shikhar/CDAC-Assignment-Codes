// A class Counter has a static member to keep track of the number of objects created. Demonstrate it by creating multiple objects.
#include<iostream>
using namespace std;
class Counter{
	static int count;
	public:
		Counter(){
			cout<<"Object created"<<endl;
			count++;	
		}

		void static display(){
			cout<<count<<endl;
		}
};
int Counter::count=0;
int main(){
	Counter o;
	Counter o2;
	Counter o3;

	Counter::display();
}