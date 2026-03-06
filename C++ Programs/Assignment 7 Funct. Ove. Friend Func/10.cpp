#include <iostream>
using namespace std;
class Car {
private:
    int speed;      // in km/h
    double mileage; // in km/l
public:
    // Constructor
    Car(int s, double m) : speed(s), mileage(m) {}
    void viewDetails() const {
        cout << "Speed: " << this->speed << " km/h" << endl;
        cout << "Mileage: " << this->mileage << " km/l" << endl;
    }
    // A non-constant member function to change the speed
    void accelerate(int newSpeed) {
        this->speed = newSpeed;
        cout << "Speed has been changed." << endl;
    }
};
int main() {
    // Creating a const object of the Car class.
    const Car myCar(80, 14.5);
    myCar.viewDetails();
    Car anotherCar(60, 18.0);
    cout << "Initial details:" << endl;
    anotherCar.viewDetails(); 
    cout << "\nAccelerating..." << endl;
    anotherCar.accelerate(90); 
    cout << "\nUpdated details:" << endl;
    anotherCar.viewDetails();
    return 0;
}