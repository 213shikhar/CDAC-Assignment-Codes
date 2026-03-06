#include<iostream>
#include<cmath>
using namespace std;

double calculateArea(int choice) {
    double area;
    if (choice == 1) {
        double r;
        cout << "Enter radius: ";
        cin >> r;
        area = 3.14 * r * r;
    } else if (choice == 2) {
        double l, b;
        cout << "Enter length and breadth: ";
        cin >> l >> b;
        area = l * b;
    } else if (choice == 3) {
        double base, h;
        cout << "Enter base and height: ";
        cin >> base >> h;
        area = 0.5 * base * h;
    }
    return area;
}

int main() {
    int choice;
    char cont;
    while (true) {
        cout << "1. Circle 2. Rectangle 3. Triangle: ";
        cin >> choice;
        cout << "Area = " << calculateArea(choice) << endl;
        cout << "Calculate again? (y/n): ";
        cin >> cont;
        if (cont == 'n') break;
    }
    return 0;
}
