#include <iostream>
using namespace std;
int main() {
    int r,c;
    cout << "Enter rows and cols: ";
    cin >> r >> c;
    int **a=new int*[r];
    int **b=new int*[r];
    int **mul=new int*[r];
    for(int i=0;i<r;i++){
        a[i]=new int[c]; b[i]=new int[c]; mul[i]=new int[c];
    }
    cout << "Enter first matrix:\n";
    for(int i=0;i<r;i++) for(int j=0;j<c;j++) cin >> a[i][j];
    cout << "Enter second matrix:\n";
    for(int i=0;i<r;i++) for(int j=0;j<c;j++) cin >> b[i][j];
    for(int i=0;i<r;i++) for(int j=0;j<c;j++){ mul[i][j]=0; for(int k=0;k<c;k++) mul[i][j]+=a[i][k]*b[k][j]; }
    cout << "Result:\n";
    for(int i=0;i<r;i++){ for(int j=0;j<c;j++) cout << mul[i][j] << " "; cout << endl; }
    return 0;
}