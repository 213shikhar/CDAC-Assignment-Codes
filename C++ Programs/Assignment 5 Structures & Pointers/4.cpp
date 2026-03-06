#include <iostream>
using namespace std;
struct Product {
    int id;
    char name[50];
    int qty;
};
int main() {
    Product p[10];
    for(int i=0;i<10;i++) {
        cout << "Enter id, name, quantity: ";
        cin >> p[i].id >> p[i].name >> p[i].qty;
    }
    int idx=0;
    for(int i=1;i<10;i++)
        if(p[i].qty > p[idx].qty) idx=i;
    cout << "Highest quantity product: " << p[idx].name << " (" << p[idx].qty << ")";
    return 0;
}