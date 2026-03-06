#include<iostream>
using namespace std;
int main() {
    // 26. Guess the secret number using loop
    int secret = 42, guess;
    while(true) {
        cout << "Guess the number: ";
        cin >> guess;
        if(guess == secret) {
            cout << "Correct! You guessed the secret number." << endl;
            break;
        } else {
            cout << "Wrong guess. Try again." << endl;
        }
    }
    return 0;
}