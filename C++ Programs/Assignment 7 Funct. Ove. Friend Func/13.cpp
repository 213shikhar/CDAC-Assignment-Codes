#include <iostream>
using namespace std;

class Counter {
    // Static member shared by all objects
    static int count;

public:
    // Constructor increments count when object is created
    Counter() {
        count++;
    }

    // Function to display number of objects created
    static void showCount() {
        cout << "Number of objects created: " << count << endl;
    }
};

// Initialize static member
int Counter::count = 0;

int main() {
    cout << "Initially: ";
    Counter::showCount();

    Counter c1;  // First object created
    Counter c2;  // Second object created

    cout << "After creating c1 and c2: ";
    Counter::showCount();

    Counter c3;  // Third object created

    cout << "After creating c3: ";
    Counter::showCount();

    return 0;
}
