// A cricket team scored runs in 10 matches. Store the runs in an array and calculate the average score.
#include <iostream>
using namespace std;

int main() {
    int score[10];
    int sum = 0;
    cout << "Enter scores: ";
    for (int i = 0; i < 10; i++) {
        cin >> score[i];
        sum += score[i];
    }
    double avg = sum / 10;
    cout << "Average Score= " << avg << endl;
}