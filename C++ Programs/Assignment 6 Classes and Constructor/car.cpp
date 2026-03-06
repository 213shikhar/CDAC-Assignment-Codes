#include "car.h"
#include<iostream>
using namespace std;
// declare and define a constructor
car::car(string brand, string model, double price){
    this->brand = brand;
    this->model = model;
    this->price = price;
}

void car::input(){
    cout<<"Enter brand, model, price: "<<endl;
    cin>>brand>>model>>price;
}

void car::display(){
    cout<<"Brand: "<<brand<<endl;
    cout<<"Model: "<<model<<endl;
    cout<<"Price: "<<price<<endl;
}