// Input an array of integers and search for a given element (linear search).
#include <iostream>
using namespace std;

int linearSearch(int arr[], int n, int k) {
    for (int i = 0; i < n; i++) {
        if (arr[i] == k) {
            return i;
        }
    }
}

int main() {
    int arr[20];
    int n, k;
    cout << "Enter number of elements: ";
    cin >> n;
    cout << "Enter elements: ";
    for (int i = 0; i < n; i++) {
        cin >> arr[i];
    }

    cout << "Enter K: ";
    cin >> k;
    cout << endl;
    cout<<linearSearch(arr, n, k);
}