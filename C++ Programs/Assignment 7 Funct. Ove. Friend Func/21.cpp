// Define two classes Point and Line. Use a friend function to check whether a point lies on a given line.
#include <iostream>
using namespace std;

class Line;
class Point {
    float x, y;

public:
    Point(float x1 = 0, float y1 = 0) {
        x = x1;
        y = y1;
    }

    // Declare friend function
    friend void checkLine(Point p, Line l);
};

class Line {
    float a, b, c; // line equation: ax + by + c = 0

public:
    Line(float a1, float b1, float c1) {
        a = a1;
        b = b1;
        c = c1;
    }

    // Declare friend function
    friend void checkLine(Point p, Line l);
};

// Friend function definition
void checkLine(Point p, Line l) {
    // Check if point satisfies ax + by + c = 0
    float result = l.a * p.x + l.b * p.y + l.c;
    cout << "Checking Point (" << p.x << ", " << p.y << ") on Line: "
         << l.a << "x + " << l.b << "y + " << l.c << " = 0" << endl;

    if (result == 0)
        cout << "Point lies on the line.\n";
    else
        cout << "Point does not lie on the line.\n";
}

int main() {
    Point p1(2, 3);
    Point p2(1, -1);

    Line l1(2, -1, -1);

    checkLine(p1, l1);
    checkLine(p2, l1);

    return 0;
}
