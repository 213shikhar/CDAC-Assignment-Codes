// A shopkeeper wants to store prices of 10 items and display the highest and lowest price.
#include<iostream>
using namespace std;

int main() {
    int price[10];
    cout<<"Enter Price:";
    for(int i=0;i<10;i++) {
        cin>>price[i];
    }

    int minPrice = price[0];
    int maxPrice = price[0];

    for(int i=1;i<10;i++) {
        if (price[i]<minPrice) {
            minPrice = price[i];
        }
        if (price[i]>maxPrice) {
            maxPrice = price[i];
        }
    }
    cout<<"Minimum Price:"<<minPrice<<endl;
    cout<<"Maximum Price:"<<maxPrice<<endl;

}