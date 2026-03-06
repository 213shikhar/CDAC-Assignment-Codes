#include <iostream>
using namespace std;
struct Car {
    char company[50];
    char model[50];
    int price;
};
int main() {
    int n;
    cout << "Enter number of cars: ";
    cin >> n;
    Car c[n];
    for(int i=0;i<n;i++) {
        cout << "Enter company, model, price: ";
        cin >> c[i].company >> c[i].model >> c[i].price;
    }
    cout << "Cars with price < 5 lakh:";
    for(int i=0;i<n;i++)
        if(c[i].price < 500000)
            cout << c[i].company << " " << c[i].model << " " << c[i].price << endl;
    return 0;
}