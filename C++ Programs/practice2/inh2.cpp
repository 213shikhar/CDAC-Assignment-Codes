// Define a class Vehicle with attributes brand and price. Derive a class Car that adds model and mileage. Display car details using single inheritance.
#include<iostream>
using namespace std;
class Vehicle{
    public:
    string brand;
    int price;
    Vehicle(string b, int p):brand(b), price(p){}
};
class Car : public Vehicle{
    public:
    string model;
    int mileage;
    Car()=default;
    // initializer syntax
    Car(string b, int p, string m, int ml):Vehicle (b, p), model(m), mileage(ml){}

    // car details
    void display(){
        cout<<"Brand: "<<brand<<", Model "<<model<<", mileage "<<mileage<<", price: "<<price<<endl;
    }
};
int main(){
    Car c1("tata", 1200000, "nexon", 15);
    Car c2("lambo", 3002000, "urus", 23);
    Car c3("suzuki", 1200, "800", 18);
    c1.display();
    c2.display();
    c3.display();
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh2.exe
Brand: tata, Model nexon, mileage 15, price: 1200000
Brand: lambo, Model urus, mileage 23, price: 3002000
Brand: suzuki, Model 800, mileage 18, price: 1200*/