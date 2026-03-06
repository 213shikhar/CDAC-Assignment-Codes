#include <iostream>
using namespace std;

class Box {
    float length, breadth, height;

public:
    // Constructor to initialize dimensions
    Box(float l, float b, float h) {
        length = l;
        breadth = b;
        height = h;
    }

    // Friend function declaration
    friend float calculateVolume(Box b);
};

// Friend function definition
float calculateVolume(Box b) {
    return b.length * b.breadth * b.height;
}

int main() {
    Box b1(3.5, 2.0, 4.0);
    Box b2(5.0, 6.0, 7.0);

    cout << "Volume of Box b1: " << calculateVolume(b1) << endl;
    cout << "Volume of Box b2: " << calculateVolume(b2) << endl;

    return 0;
}