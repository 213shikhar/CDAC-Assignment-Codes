// Define two classes Student and Exam. Use a friend function to access private marks of Student in Exam for grade calculation.
#include <iostream>
using namespace std;

class Student;
class Exam {
public:
    // Declaration of the function that will be a friend of Student
    static void calculateGrade(Student s);
};

class Student {
    string name;
    int marks;

public:
    // Constructor
    Student(string n, int m) {
        name = n;
        marks = m;
    }

    // Declare a member function of Exam as a friend
    friend void Exam::calculateGrade(Student s);
};

// Define the friend function outside class
void Exam::calculateGrade(Student s) {
    cout << "Student: " << s.name << ", Marks: " << s.marks << ", Grade: ";
    if (s.marks >= 90)
        cout << "A+" << endl;
    else if (s.marks >= 75)
        cout << "A" << endl;
    else if (s.marks >= 60)
        cout << "B" << endl;
    else if (s.marks >= 40)
        cout << "C" << endl;
    else
        cout << "Fail" << endl;
}

int main() {
    Student s1("Shikhar", 92);
    Student s2("Ram", 68);
    Student s3("Shyam", 35);

    Exam::calculateGrade(s1);
    Exam::calculateGrade(s2);
    Exam::calculateGrade(s3);

    return 0;
}