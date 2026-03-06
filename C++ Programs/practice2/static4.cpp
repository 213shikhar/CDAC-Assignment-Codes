// Write a program where class Student has static data member totalStudents. Increment it whenever a new student object is created.
#include<iostream>
using namespace std;
class Student{
	static int totalStudent;
	public:
    // constructor
	Student(){
		totalStudent++;
	}
	void static displayCount(){
		cout<<"Total number of student: "<<totalStudent<<endl;
	}
};

int Student::totalStudent=0;
int main(){
	// creating student objects
	Student s1;
	Student s2;
	Student s3;
	Student s4;
	Student s5;
	Student s6;
	
	// displaying total students
	Student::displayCount();
}