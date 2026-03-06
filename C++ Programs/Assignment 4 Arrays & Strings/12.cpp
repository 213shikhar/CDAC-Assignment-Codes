#include <iostream>
using namespace std;

// Function to input matrix
void inputMatrix(int mat[10][10], int row, int col) {
    cout << "Enter elements of the matrix (" << row << "x" << col << "):\n";
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < col; j++) {
            cin >> mat[i][j];
        }
    }
}

// Function to display matrix
void displayMatrix(int mat[10][10], int row, int col) {
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < col; j++) {
            cout << mat[i][j] << " ";
        }
        cout << endl;
    }
}

// Function to multiply two matrices
void multiplyMatrices(int mat1[10][10], int mat2[10][10], int result[10][10], 
                      int r1, int c1, int r2, int c2) {
    // Initialize result matrix with 0
    for (int i = 0; i < r1; i++) {
        for (int j = 0; j < c2; j++) {
            result[i][j] = 0;
        }
    }

    // Matrix multiplication
    for (int i = 0; i < r1; i++) {
        for (int j = 0; j < c2; j++) {
            for (int k = 0; k < c1; k++) {
                result[i][j] += mat1[i][k] * mat2[k][j];
            }
        }
    }
}

int main() {
    int mat1[10][10], mat2[10][10], result[10][10];
    int r1, c1, r2, c2;

    // Input rows and columns for first matrix
    cout << "Enter rows and columns for first matrix: ";
    cin >> r1 >> c1;

    // Input rows and columns for second matrix
    cout << "Enter rows and columns for second matrix: ";
    cin >> r2 >> c2;

    // Check if multiplication is possible
    if (c1 != r2) {
        cout << "Matrix multiplication not possible! (Columns of first != Rows of second)\n";
        return 0;
    }

    // Input matrices
    inputMatrix(mat1, r1, c1);
    inputMatrix(mat2, r2, c2);

    // Multiply matrices
    multiplyMatrices(mat1, mat2, result, r1, c1, r2, c2);

    // Display result
    cout << "\nResultant Matrix:\n";
    displayMatrix(result, r1, c2);

    return 0;
}
