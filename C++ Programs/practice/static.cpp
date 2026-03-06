// STATIC DATA MEMBERS AND METHODS
#include<iostream>
using namespace std;
class Student{
    int id;
    string name;
    public:
        // static member declare
        static int count;
        Student(int i, string n){
            i=id;
            n=name;
            count++;
        }
        void display(){
            cout<<name<<id<<endl;
        }

        void static showCount(){
            cout<<count<<endl;
            // cout<<name<<endl;    // not allowed
        }
};
// static member initialized
int Student::count=0;
int main(){
    Student s1(213, "shikhar");
    Student s2(201, "adam");
    Student s3(229, "joe");
    Student s4(229, "joe");
    Student s5(229, "joe");
    Student s6(229, "joe");
    cout<<Student::count<<endl; // accessing DATA MEMBER using class name
    Student::showCount(); // accessing METHOD using class name

}