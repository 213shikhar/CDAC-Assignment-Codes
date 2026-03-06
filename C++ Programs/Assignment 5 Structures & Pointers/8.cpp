#include <iostream>
using namespace std;
struct BankAccount {
    int acc;
    char name[50];
    float bal;
};
int main() {
    int n;
    cout << "Enter number of customers: ";
    cin >> n;
    BankAccount b[n];
    for(int i=0;i<n;i++) {
        cout << "Enter acc, name, balance: ";
        cin >> b[i].acc >> b[i].name >> b[i].bal;
    }
    cout << "Customers with balance < 1000:";
    for(int i=0;i<n;i++)
        if(b[i].bal < 1000)
            cout << b[i].acc << " " << b[i].name << " " << b[i].bal << endl;
    return 0;
}