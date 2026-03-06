/*
10.	Write a program to calculate grade of a student based on marks:
•	90–100 → A
•	75–89 → B
•	50–74 → C
•	Below 50 → Fail
 */
#include <iostream>
using namespace std;
int main() {
    int marks;
    while(1) {
        cout << "Enter your marks: ";
        cin >> marks;

        if (marks>=90 && marks<=100) {
            cout << "Grade A";
        }
        else if (marks>=75 && marks<=89) {
            cout << "Grade B";
        }
        else if (marks>=50 && marks<=74) {
            cout << "Grade C";
        }
        else {
            cout << "Grade Fail";
        }
    }
    return 0;
}