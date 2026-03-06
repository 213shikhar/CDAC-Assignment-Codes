// Write a program to add 2 matrix
#include <iostream>
using namespace std;

void inMatrix(int arr[][10], int r, int c) {
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            cin>>arr[i][j];
        }
    }
}

void outMatrix(int arr[][10], int r, int c) {
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            cout<<arr[i][j]<<" ";
        }
        cout<<endl;
    }
}

void addMatrix(int arr1[][10], int arr2[][10], int r, int c) {
    int arr3[10][10];
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            arr3[i][j] = arr1[i][j] + arr2[i][j];
        }
    }
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            cout<<arr3[i][j]<<" ";
        }
        cout<<endl;
    }
}

int main() {
    int r1, c1, r2, c2;
    int arr1[10][10], arr2[10][10];
    cout << "Enter rows and columns of matrix A:" << endl;
    cin>>r1>>c1;
    cout << "Enter rows and columns of matrix B:" << endl;
    cin>>r2>>c2;

    inMatrix(arr1, r1, c1);
    inMatrix(arr2, r2, c2);

    outMatrix(arr1, r1, c1);
    outMatrix(arr2, r2, c2);
    cout<<endl<<endl;
    addMatrix(arr1, arr2, r1, c1);

    return 0;
}