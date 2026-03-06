#include <iostream>
using namespace std;

void inputArr(int arr[][10], int r, int c) {
    cout << "Enter elements: ";
    for (int i = 0; i < r; i++) {
        for (int j=0; j<c; j++) {
            cin>>arr[i][j];
        }
    }
}

void disArr(int arr[][10], int r, int c) {
    cout << "Array elements: "<< endl;
    for (int i=0; i < r; i++) {
        for (int j=0; j<c; j++) {
            cout<<arr[i][j]<<" ";
        }
        cout<<endl;
    }
}

int main() {
    int r, c;
    cout<<"Enter rows and columns of array: ";
    cin>>r>>c;
    int arr[10][10];
    inputArr(arr, r, c);
    disArr(arr, r, c);

    return 0;
}