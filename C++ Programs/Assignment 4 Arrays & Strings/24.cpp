// 24. A school wants to generate student IDs by combining first three letters of name + roll number.
#include <iostream>
#include <string>
using namespace std;

string generateID(string name, string roll) {
    return name.substr(0, 3) + roll;
}

int main() {
    string name, roll;
    cout << "Enter name: ";
    cin >> name;
    cout << "Enter roll number: ";
    cin >> roll;
    cout << "Student ID: " << generateID(name, roll);
    return 0;
}
