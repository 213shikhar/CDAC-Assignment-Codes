// Implement diamond problem using classes A, B, C, and D, and show how virtual keyword resolves it.
#include <iostream>
using namespace std;
class A {
public:
    int value;
    A() {
        value = 0;
    }
    void setValue(int v) {
        value = v;
    }
    void showValue() {
        cout << "Value in A: " << value << endl;
    }
};
// Derived class B from A (w/o virtual)
class B : virtual public A {   // virtual
public:
    void setB() {
        cout << "B is setting value to 10" << endl;
        setValue(10);
    }
};
// Derived class C from A (w/o virtual)
class C : virtual public A {   // virtual
public:
    void setC() {
        cout << "C is setting value to 20" << endl;
        setValue(20);
    }
};
// Derived class D from B and C
class D : public B, public C {
public:
    void showD() {
        cout << "Final value seen in D: " << value << endl;
    }
};
int main() {
    D obj;
    obj.setB();   // sets value from B
    obj.showD();
    obj.setC();   // sets value from C
    obj.showD();
    // No ambiguity because only one copy of A exists
    obj.showValue();
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh14.exe
B is setting value to 10
Final value seen in D: 10
C is setting value to 20
Final value seen in D: 20
Value in A: 20*/