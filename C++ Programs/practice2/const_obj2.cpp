// Define a class Product with attributes name, price. Write a constant function getPrice() to return price. Create a const object and call only constant functions.
#include<iostream>
using namespace std;
class Product{
    int price;
    string name;
    public:
    // constructor
        Product(int p, string n):price(p), name(n) {}
    // const method
        int getPrice() const{
            return price;
        }
        // non const method
        void displayInfo(){
            cout<<name<<" "<<price<<endl;
        }
    };
    int main(){
        const Product o1(120000, "laptop");
        const Product o2(10000, "phone");
        const Product o3(14000, "watch");
        cout<<o1.getPrice()<<endl;
        cout<<o2.getPrice()<<endl;
        cout<<o3.getPrice()<<endl;
        // accessing non const method
        // o1.displayInfo(); 
    }