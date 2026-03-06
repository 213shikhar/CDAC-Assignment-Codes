// Create a class University, derive College from it, and then derive Student from College. Each class should have its own details and display function.
#include<iostream>
using namespace std;
class University{
    public:
    string uniName;

    University(){
        uniName = "AKTU";
    }

    void display(){
        cout<<"name of university: "<<uniName;
    }
};
class College:public University{
    public:
    int collegeId;
    string collName;
    College(){
        collegeId = 030;
        collName="IPEC";
    }
    void displayCollege(){
        cout<<"name of college: "<<collName<<endl;
    }
};
class Student:public College{
    public:
    int roll;
    string name;
    Student(){
        roll = 213;
        name = "shikhar";
    }
    void displayStudent(){
        cout<<"roll: "<<roll<<", name: "<<name<<", college: "<<collName<<", university name: "<<uniName<<endl;
    }
};
int main(){
    Student s1;
    s1.displayStudent();
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh4.exe
roll: 213, name: shikhar, college: IPEC, university name: AKTU*/