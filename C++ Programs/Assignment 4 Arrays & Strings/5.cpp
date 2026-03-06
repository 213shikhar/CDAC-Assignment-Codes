// Store 20 numbers in an array and count how many are even and odd.
#include <iostream>
using namespace std;

int countEvenOdd(int arr[], int n) {
    int eCount = 0;
    int oCount = 0;
    for (int i=0; i<n-1; i++) {
        if (arr[i] % 2 == 0) {
            eCount++;
        }
        else {
            oCount++;
        }
    }
    cout<<"Even: "<<eCount<<endl;
    cout<<"Even: "<<oCount<<endl;

    return 0;
}
int main() {

    int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20};
    countEvenOdd(arr, 20);
    return 0;
}