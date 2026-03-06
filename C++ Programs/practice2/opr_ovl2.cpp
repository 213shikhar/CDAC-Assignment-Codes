// Define a class Distance with feet and inches. Overload the + operator to add two distances.
#include <iostream>
using namespace std;

class Distance{
	int feet;
	int inches;
	public:
		Distance(){
			feet = 5;
			inches = 7;
		}
		Distance(int f, int i):feet(f), inches(i){}
		// created add opr overloading
        // passing obj by refference
		Distance operator +(const Distance &d){
			Distance t;
			t.feet = feet + d.feet;
			t.inches = inches + d.inches;
            return t;
		}
		void display(){
			cout<<feet<<"' "<<inches<<"''"<<endl;
		}
};
int main(){
	Distance d1;
	Distance d2(5,10);
	d1.display();
	d2.display();
	Distance d3;
	d3=d1+d2;
	d3.display();
	return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./opr_ovl2.exe
5' 7''
5' 10''
10' 17''*/