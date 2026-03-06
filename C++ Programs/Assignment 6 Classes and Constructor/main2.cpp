#include "car.h"
#include<iostream>
using namespace std;

int main(){
    car c[5];
    for(int i=0; i<5; i++){
        c[i].input();
    }
    for(int i=0; i<5; i++){
        c[i].display();
    }
}