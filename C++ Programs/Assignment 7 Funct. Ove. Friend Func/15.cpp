// Write a program where class Student has static data member totalStudents. Increment it whenever a new student object is created.

#include <iostream>
using namespace std;

class Student {
    string name;
    int rollNo;
    // Static data member shared among all objects

    static int totalStudents;

public:
    // Constructor
    Student(string n, int r) {
        name = n;
        rollNo = r;
        totalStudents++; // increment when new student is created
    }

    // Display student details
    void display() {
        cout << "Name: " << name << ", Roll No: " << rollNo << endl;
    }

    // Static function to show total number of students
    static void showTotalStudents() {
        cout << "Total Students: " << totalStudents << endl;
    }
};

// Initialize static member // defined
int Student::totalStudents = 0;

int main() {

    Student s1("Shikhar", 101);
    Student s2("James", 102);

    cout << "\nAfter creating s1 and s2:" << endl;
    s1.display();
    s2.display();
    Student::showTotalStudents();

    Student s3("Charlie", 103);

    cout << "\nAfter creating s3:" << endl;
    s3.display();
    Student::showTotalStudents();

    return 0;
}
