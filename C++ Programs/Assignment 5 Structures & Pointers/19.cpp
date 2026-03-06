#include <iostream>
using namespace std;
int main() {
    int n;
    cin>>n;

    char **names = new char*[n];
    for (int i=0; i<n; i++) {
        names[i] = new char[50];
        cin>>names[i];
    }

    for (int i=0; i<n; i++) {
        cout<<names[i]<<endl;
    }
    for (int i=0; i<n; i++) {
        delete[] names[i];
    }
    delete[] names;

    return 0;
}