#include<iostream>
#include"Student.h"
using namespace std;

int main(){
    Student s1(123, "Shik", 98.76);
    Student s2(153, "abcd", 54.76);
    Student s3(173, "efgh", 79.80);

    s1.grade(98.76);
    s1.display();
    
    s2.grade(54.76);
    s2.display();
    
    s3.grade(79.80);
    s3.display();
}