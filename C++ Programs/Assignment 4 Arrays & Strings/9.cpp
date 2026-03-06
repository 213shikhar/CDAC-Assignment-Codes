// A class of 30 students appeared in a test. Store marks in an array and display the highest scorer.
#include <iostream>
using namespace std;

void highMarks(int m[]) {
    int h = m[0];
    for (int i = 1; i < 10; i++) {
        if (m[i] > h) {
            h = m[i];
        }
    }
    cout << h << endl;
}

int main() {
    int marks[10];
    cout << "Enter Marks : ";
    for (int i = 0; i < 10; i++) {
        cin >> marks[i];
    }
    highMarks(marks);
    return 0;
}