#include <iostream>
using namespace std;
struct Student {
    char name[50];
    int roll;
    float marks[3];
};
int main() {
    Student s;
    cout << "Enter name: ";
    cin >> s.name;
    cout << "Enter roll number: ";
    cin >> s.roll;
    cout << "Enter marks in 3 subjects: ";
    for(int i=0;i<3;i++) cin >> s.marks[i];
    float avg = (s.marks[0]+s.marks[1]+s.marks[2])/3;
    cout << "Average Marks: " << avg;
    return 0;
}