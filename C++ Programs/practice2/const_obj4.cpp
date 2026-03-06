// Design a class Car with speed and mileage. Demonstrate the use of a const object to only view details.
#include<iostream>
using namespace std;
class Car{
	double speed;
	double mileage;
	public:
		Car(double s, double m):speed(s), mileage(m){}
		void showDetails() const{
			cout<<speed<<" "<<mileage<<endl;
		}		
		void details(){
			cout<<speed<<" "<<mileage<<endl;
		}
		
};
int main(){
	const Car o1(240.00, 122.43);
	o1.showDetails();
	// o1.details();
}