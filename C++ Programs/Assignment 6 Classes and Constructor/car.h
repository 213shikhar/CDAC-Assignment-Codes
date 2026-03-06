#include<iostream>
using namespace std;
class car{
    string brand, model;
    double price;
    
    public:
        car() = default;
        // declare and define a constructor
        car(string brand, string model, double price);
        void input();
        void display();
};