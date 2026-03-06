// Create a base class Person with data members name and age. Derive a class Student that adds rollNumber and marks. Write a program to display details of a student.
#include<iostream>
using namespace std;
class Person{
    public:
    string name;
    int age;
        Person(){
            name="Shikhar";
            age=22;
        }
};
class Student:public Person{
    int roll;
    int marks;
    public:
        Student(){
            roll = 5;
            marks = 98;
        }
        void showDetails(){
            cout<<"Student roll no.: "<<roll<<", name: "
            <<name<<", age: "<<age<<", marks: "<<marks<<endl;
        }
};
int main(){
    Student s1;
    s1.showDetails();
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh.exe 
Student roll no.: 5, name: Shikhar, age: 22, marks: 98*/