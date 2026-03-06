#include<iostream>
#include<string> // Include for std::string
using namespace std;

class Student{
    const int roll_no;
    string name;

public:
    // Constructor with member initializer list for const member
    Student(int r, const string& n) : roll_no(r), name(n) {}

    // A non-const member function
    void setName(const string& newName) {
        this->name = newName;
        cout << "Name changed." << endl;
    }

    // A const member function
    void display() const {
        cout << "Roll No: " << this->roll_no << endl;
        cout << "Name: " << this->name << endl;
    }
};

int main() {
    // Create a const object of Student
    const Student s1(101, "John Doe");

    cout << "Accessing const object s1:" << endl;
    // Calling a const member function on a const object is allowed.
    s1.display();

    cout << "\nAccessing non-const object s2:" << endl;
    Student s2(102, "Alice");
    s2.display(); // Calling const function is fine.
    s2.setName("Alice Smith"); // Calling non-const function is also fine.
    s2.display();

    return 0;
}