#include <iostream>
using namespace std;
class Student{
    // declaring variables
    int roll_no;
    string name;
    double marks;

    // declaring methods
    public:
        Student() = default;
        Student(int roll_no, string name, double marks);
        
        void grade(double marks);
        
        void display();
};