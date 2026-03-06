#include<iostream>
using namespace std;
class Area {
    public:
    int calculate(int r) {
        return 3.14*r*r;
    }
    int calculate(int l, int b) {
        return l * b;
    }
    double calculate(double base, double height) {
        return 0.5 * (base * height);
    }
};
int main() {
    Area myArea;
    cout<<myArea.calculate(5);
    cout<<myArea.calculate(2, 4);
    cout<<myArea.calculate(4.5, 8.1);
}