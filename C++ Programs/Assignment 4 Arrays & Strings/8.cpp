// Write a program to merge two arrays into a third array.
#include <iostream>
using namespace std;

void mergeArray(int arr1[], int n1, int arr2[], int n2, int arr3[]) {
    // copying arr1 to arr3
    for (int i = 0; i < n1; i++) {
        arr3[i] = arr1[i];
    }

    // copying arr2 to arr3
    for (int i = 0; i < n2; i++) {
        arr3[n1 + i] = arr2[i];
    }


}

int main() {
    int n1, n2;
    cout << "Enter size 1: ";
    cin >> n1;
    int arr1[n1];
    cout << "Enter elements: ";
    for (int i = 0; i < n1; i++) {
        cin >> arr1[i];
    }

    cout << "Enter size 2: ";
    cin >> n2;
    int arr2[n2];
    cout << "Enter elements: ";
    for (int i = 0; i < n2; i++) {
        cin >> arr2[i];
    }

    int n3 = n1+n2;
    int arr3[n3];

    mergeArray(arr1, n1, arr2, n2, arr3);
    cout << "Merged Array : ";
    for (int i = 0; i < n3; i++) {
        cout << arr3[i] << " ";
    }
    return 0;
}