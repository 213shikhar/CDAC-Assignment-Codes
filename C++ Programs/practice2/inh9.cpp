// Define class Teacher with subject, class Researcher with specialization, and class Professor that inherits from both.
#include <iostream>
using namespace std;
class Teacher {
protected:
    string subject;
public:
    Teacher(string sub = "Unknown") {
        subject = sub;
    }
    void showTeacher() const {
        cout << "Teaches Subject : " << subject << endl;
    }
};
class Researcher {
protected:
    string specialization;
public:
    Researcher(string spec = "None") {
        specialization = spec;
    }
    void showResearcher() const {
        cout << "Research Specialization : " << specialization << endl;
    }
};
// derived classes
class Professor : public Teacher, public Researcher {
private:
    string name;
public:
    Professor(string n, string sub, string spec):Teacher(sub), Researcher(spec) {
        name = n;
    }
    void showProfessor() const {
        cout << "Professor Information:" << endl;
        cout << "Name : " << name << endl;
        showTeacher();
        showResearcher();
    }
};
int main() {
    Professor p1("Dr. Sharma", "Computer Science", "Artificial Intelligence");
    p1.showProfessor();
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh9.exe
Professor Information:
Name : Dr. Sharma
Teaches Subject : Computer Science
Research Specialization : Artificial Intelligence*/