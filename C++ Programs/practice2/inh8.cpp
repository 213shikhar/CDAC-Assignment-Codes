// Create class Father and Mother with attributes. Derive Child that inherits traits from both parents.
#include <iostream>
using namespace std;
class Father {
protected:
    string fatherName;
    string fatherTrait;
public:
    Father(string name = "Unknown", string trait = "Hardworking") {
        fatherName = name;
        fatherTrait = trait;
    }
    void showFather() const {
        cout << "Father's Name : " << fatherName << endl;
        cout << "Father's Trait: " << fatherTrait << endl;
    }
};
class Mother {
protected:
    string motherName;
    string motherTrait;
public:
    Mother(string name = "Unknown", string trait = "Caring") {
        motherName = name;
        motherTrait = trait;
    }
    void showMother() const {
        cout << "Mother's Name : " << motherName << endl;
        cout << "Mother's Trait: " << motherTrait << endl;
    }
};
// Derived class
class Child : public Father, public Mother {
private:
    string childName;
public:
    Child(string cName, string fName, string fTrait, string mName, string mTrait)
        : Father(fName, fTrait), Mother(mName, mTrait) {
        childName = cName;
    }

    void showChild() const {
        cout << "Child Information:" << endl;
        cout << "Child's Name  : " << childName << endl;
        cout << "Inherited Traits: " << fatherTrait << " & " << motherTrait << endl;
    }
};
int main() {
    Child c1("Shikhar", "Rajnish", "hardworking", "Reena", "Intelligent");
    cout << "Parents Information:" << endl;
    c1.showFather();
    c1.showMother();
    c1.showChild();
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh8.exe
Parents Information:
Father's Name : Rajnish
Father's Trait: hardworking
Mother's Name : Reena
Mother's Trait: Intelligent
Child Information:
Child's Name  : Shikhar
Inherited Traits: hardworking & Intelligent*/