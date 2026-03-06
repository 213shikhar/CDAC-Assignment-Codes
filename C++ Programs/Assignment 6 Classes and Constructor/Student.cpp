#include <iostream>
#include "Student.h"
using namespace std;

// defining each method
Student::Student(int roll_no, string name, double marks){
    this->roll_no = roll_no;
    this->name = name;
    this->marks = marks;
}

void Student::grade(double marks){
    if(marks>=90){
        cout<<"Grade A"<<endl;
    }
    else if(marks>=70){
        cout<<"Grade B"<<endl;
    }
    else {
        cout<<"Grade C"<<endl;
    }
}
void Student::display(){
    cout<<"Roll No.: "<<roll_no<<endl;
    cout<<"Name: "<<name<<endl;
    cout<<"Marks: "<<marks<<endl;
}