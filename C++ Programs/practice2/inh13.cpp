// Demonstrate hybrid inheritance using a class Student inheriting from Person, and then Result inheriting from both Exam and Sports. Resolve ambiguity using scope resolution.
#include <iostream>
using namespace std;
class Person {
protected:
    string name;
    int age;
public:
    void setPerson(string n, int a) {
        name = n;
        age = a;
    }
    void showPerson() {
        cout << "Name: " << name << ", Age: " << age << endl;
    }
};
class Student : public Person {
protected:
    int rollNo;
public:
    void setStudent(int r) {
        rollNo = r;
    }
    void showStudent() {
        cout << "Roll No: " << rollNo << endl;
    }
};
class Exam {
protected:
    int marks;
public:
    void setExam(int m) {
        marks = m;
    }
    void display() {   // same function name as in Sports
        cout << "Exam Marks: " << marks << endl;
    }
};
class Sports {
protected:
    int score;
public:
    void setSports(int s) {
        score = s;
    }
    void display() {   //same function name as Exam
        cout << "Sports Score: " << score << endl;
    }
};
// Hybrid
class Result : public Student, public Exam, public Sports {
public:
    void showResult() {
        cout << "Final Result:" << endl;
        showPerson();   // From Person
        showStudent();  // From Student
        // Ambiguity resolution using ::
        Exam::display();
        Sports::display();
        cout << "Total (Marks + Score): " << (marks + score) << endl;
    }
};
int main() {
    Result r;
    r.setPerson("Shikhar", 20);
    r.setStudent(101);
    r.setExam(85);
    r.setSports(15);
    r.showResult();
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh13.exe
Final Result:
Name: Shikhar, Age: 20
Roll No: 101
Exam Marks: 85
Sports Score: 15
Total (Marks + Score): 100*/