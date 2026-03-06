#include <iostream>
#include <string>

using namespace std;

class Product {
private:
    string name;
    double price;

public:
    // Constructor
    Product(const string& n, double p) : name(n), price(p) {}

    // Constant member function to get the price
    double getPrice() const {
        return this->price;
    }

    // Non-constant member function to set the price
    void setPrice(double newPrice) {
        this->price = newPrice;
    }

    // Constant member function to display product info
    void display() const {
        cout << "Product Name: " << this->name << endl;
        cout << "Price: " << this->price << endl;
    }
};

int main() {
    // Create a const object of Product
    const Product p1("Laptop", 1200.50);
    
    cout << "Price is: " << p1.getPrice() << endl;

    // Calling another constant member function is also allowed.
    p1.display();

    Product p2("Mouse", 25.00);
    p2.display();
    cout << "Updating price of p2..." << endl;
    p2.setPrice(22.50); // Allowed on a non-const object
    p2.display();

    return 0;
}