// Create a class Matrix and overload the * operator to perform multiplication of two matrices
#include <iostream>
using namespace std;

class Matrix {
    int rows, cols;
    int mat[20][20];

public:
    // constructor
    Matrix(int r = 0, int c = 0) {
        rows = r;
        cols = c;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                mat[i][j] = 0;
            }
        }
    }
    // input matrix
    void input() {
        cout << "Enter elements:\n";
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                cin >> mat[i][j];
            }
        }
    }
    // display
    void display() const {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                cout << mat[i][j] << " ";
            }
            cout << endl;
        }
    }
    // overload * operator
    Matrix operator*(const Matrix &m) {
        Matrix result(rows, m.cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < m.cols; j++) {
                result.mat[i][j] = 0;
                for (int k = 0; k < cols; k++) {
                    result.mat[i][j] += mat[i][k] * m.mat[k][j];
                }
            }
        }
        return result;
    }
};

int main() {
    int r1, c1, r2, c2;
    cout << "Enter rows and cols of matrix 1: ";
    cin >> r1 >> c1;
    Matrix A(r1, c1);
    A.input();
    cout << "Enter rows and cols of matrix 2: ";
    cin >> r2 >> c2;
    Matrix B(r2, c2);
    B.input();
    cout << "\nResultant matrix:\n";
    Matrix C = A * B;   // overloading *
    C.display();
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./opr_ovl4.exe
Enter rows and cols of matrix 1: 2 3
Enter elements:
2 1 5 3 5 7
Enter rows and cols of matrix 2: 2 3
Enter elements:
1 6 3 2 8 4

Resultant matrix:
4 20 10
13 58 29*/