#include<iostream>
using namespace std;
int main() {
    int votes1, votes2;
    char choice = 'y';
    while(choice == 'y' || choice == 'Y') {
        cout << "Enter votes for Candidate 1: ";
        cin >> votes1;
        cout << "Enter votes for Candidate 2: ";
        cin >> votes2;

        string result = (votes1 > votes2) ? "Candidate 1 Wins!" :
                        (votes2 > votes1) ? "Candidate 2 Wins!" :
                        "It's a Tie!";

        cout << result << endl;

        cout << "Do you want to continue? (y/n): ";
        cin >> choice;
    }
    return 0;
}
