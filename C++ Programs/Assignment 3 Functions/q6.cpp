// Create a function that takes an array of integers and returns the sum of even numbers.
#include <iostream>
using namespace std;

int evenSum(int n[]) {
    int sum = 0;
    for (int i = 0; i < 10; i++) {
        if (n[i] % 2 == 0) {
            sum += n[i];
        }
    }
    return sum;
}

int main() {
    int n[10] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    cout << evenSum(n) << endl;
    return 0;
}